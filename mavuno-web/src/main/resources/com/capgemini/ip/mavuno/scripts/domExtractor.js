var seleniumGlobal=[];/* To capture the dom details. */
var globalDOM=[];
var eventCapture="none"; /* To  capture the events "onclick" when the capture mode is enabled. */
var elems=[];
var readElementsChar="";
var elementBy ="";
var elementByValue ="";
var waitAfterIteration = 1000;
/**
* Called during the script load phase.
*/
function init(){
       var i = 0;
       var position ;
       var id ;
       var attributes ;
       var xpath;
       var text;
       var textSize;
       var name;
       var domElement ;
       var value;
       var x1Val;
       var x2Val;
       var y1Val;
       var y2Val;
       var positionIFrame ;
       var height;
       var width;
       
       getElements();
       
    for(i = 0; i< elems.length; i++){           
       domElement = elems[i];
       /* nodeType == 1 Represents an element*/
       if(domElement && domElement.nodeType == 1){            
              value="\'\'";
           tagName = "\'" + domElement.tagName + "\'";
                     if(domElement.value){
                            value = domElement.value.length>0?"\""+ encodeURIComponent(domElement.value).replace(/'/g,"\\'")+ "\"":"\'\'";
                     }
                      name = getName(domElement);
               position = getPosition(domElement);
               id = getId(domElement);  
               attributes = getAttributes(domElement);
               xpath=getPathTo(domElement);
               text="";
              textSize="";
        
              if(domElement.offsetHeight > 0 &&  domElement.offsetWidth > 0 && isVisible(domElement)){
            	  if(domElement.childNodes[0] &&  domElement.childNodes[0].nodeType == 3 && domElement.childNodes[0].nodeValue.length>0){                                
                      text=domElement.childNodes[0].nodeValue;                                                                 
                  }else if(domElement.childNodes[1] &&  domElement.childNodes[1].nodeType == 3 && domElement.childNodes[1].nodeValue.length>0){
                      text=domElement.childNodes[1].nodeValue;                                      
                  }
            	  if(text){
            		  text = text.replace(/(\r\n|\n|\r)/gm,'');
                      text =  encodeURIComponent(text.replace(/^\s+|\s+$/gm,''));
                  }
                  if(domElement.innerText || domElement.textContent){
                      textSize = parseInt(getTextSize(domElement),10);
                  }                    
                  text = text?text:"";
                  textSize = textSize?textSize:0;
                     
              if(domElement.ownerDocument !== document) {
                     
                     var ele_frame=getFrameForDocument(domElement.ownerDocument);
                           var frame_path=getPathTo(ele_frame[0]);
                           xpath="IFRAME("+"xpath="+frame_path+")~"+xpath;
                           positionIFrame = getPosition(ele_frame[0]);
                           
                            x1Val = parseInt(position.x) + parseInt(positionIFrame.x);
                            x2Val = parseInt(position.x + domElement.offsetWidth) + parseInt(positionIFrame.x);
                            y1Val = parseInt(position.y) + parseInt(positionIFrame.y);
                            y2Val = parseInt(position.y + domElement.offsetWidth) + parseInt(positionIFrame.y);
                            if(domElement.offsetHeight >= domElement.scrollHeight){
                                  height=domElement.offsetHeight;
                            }else {
                                  height=domElement.scrollHeight;
                            }
                            if(domElement.offsetWidth >= domElement.scrollWidth){
                            	width=domElement.offsetWidth;
                          }else {
                        	  width=domElement.scrollWidth;
                          }
              }else{
                            x1Val = parseInt(position.x);
                            x2Val = parseInt(position.x + domElement.offsetWidth);
                            y1Val = parseInt(position.y);
                            y2Val = parseInt(position.y + domElement.offsetWidth);
                            if(domElement.offsetHeight >= domElement.scrollHeight){
                                  height=domElement.offsetHeight;
                            }else {
                                  height=domElement.scrollHeight;
                            }if(domElement.offsetWidth >= domElement.scrollWidth){
                            	width=domElement.offsetWidth;
                            }else {
                            	width=domElement.scrollWidth;
                            }
                     }
              
              xpath = xpath.toUpperCase();
              seleniumGlobal.push('{"position": {"x":'+ parseInt(position.x)+' , "y":'+ parseInt(position.y)+'},"dimension": {"w":'+ parseInt(width) +', "h":' + parseInt(height) +'}, "path": "'+ xpath +'", "id": '+ id + ', "name": ' + name +  ', "tagName": ' + tagName +  ', "value": ' + value + ', "x1": ' + x1Val + ', "y1": ' + y1Val + ', "x2": ' + x2Val + ', "y2": ' + y2Val + ","+ attributes+ ',"text": "'+ text +'","textsize": ' + textSize + '}');
         }
       }
    }
}

function sleep(count){     
       if(count % 1000 === 0){
              setTimeout(function() {  }, 1);
       }
}

function getElements(){
       if(readElementsChar !=""){/*used for target execution*/
              if(readElementsChar == 'A'){
                     getAllElements();
              }else if(readElementsChar == 'NI'){
                     getNonIFrameElements();
              }else if(readElementsChar == 'I'){
                     getIFrameElements();
              }
       }else{/*this is used for reference execution*/
              if(elementBy == 'XPATH'){
                     if(elementByValue.indexOf("IFRAME") > -1){ /* IFRAME exists*/                     
                           elementByValue =elementByValue.replace("IFRAME(xpath=", ""); /*remove first IFrame. */
                           var xpaths =elementByValue.split('~'); /*split for iFrameXpath and iFrame element xpath; */
                           var iFrameXpath = xpaths[0].replace(")","");
                           var elementXpath = xpaths[1];                          
                           var iFrame=document.evaluate(iFrameXpath, document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;
                           if(iFrame != null){
                                  var element = iFrame.contentDocument.evaluate(elementXpath, iFrame.contentDocument, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;
                                  elems.push(element);
                           }
                     }else{ /* elementByXpath */
                           elems.push(document.evaluate(elementByValue,document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue);
                     }
              }
       }
}

function getId(domElement){
       return ((domElement).id && (domElement).id !=null && (domElement).id.length >0)? "\""+ encodeURIComponent(domElement.id).replace(/'/g,"\\'")+ "\"": "\' \' ";
}

function getName(domElement){
       return (domElement.name && domElement.name != null && domElement.name.length > 0) ? "\'" + domElement.name + "\'" : "\' \' ";
}
function getAllElements(){
       getNonIFrameElements();
       getIFrameElements(); 
       return;
}

function getNonIFrameElements(){

       var html_elems = document.getElementsByTagName("*");
       for(var i = 0; i< html_elems.length; i++){
              elems.push(html_elems[i]);
       }
       return;
}
function getIFrameElements(){
       var frameElems ="";
       try{
        if (top.document || top.document.domain){
              var element_frame=document.querySelectorAll('iframe,frame');
              for(var i = 0; i < element_frame.length; i++){
                     if(element_frame[i].contentDocument){
                            frameElems = element_frame[i].contentDocument.getElementsByTagName("*");
                     }else{
                            frameElems = element_frame[i].contentWindow.document.getElementsByTagName("*");
                     }
                     for(var i = 0; i< frameElems.length; i++){
                           elems.push(frameElems[i]);
                     }
              }
        }
    }catch(e) {
       
    }
    return;
}

function getAttributes(ele){
       var attr = ele.attributes;
       var keyList = "";
       var key;
       var val;
       var data;
       var at;
       if(attr){ 
               data = "'attributes': {";
              for(var i=0;i<attr.length;i++){
                     at = attr[i];
                     if(at.specified){ 
                            key = at.name;
                           val = encodeURIComponent(at.value);
                           if(key.match(/[\w]+/)){
                                  if(keyList.indexOf(key) <= -1 ){
                                         data+="'"+key+"':'"+val.replace(/'/g,"\\'")+"',";
                                         keyList = keyList +";|"+ key;
                                  }
                           }
                     }
              }
              if(data.charAt(data.length-1) == ','){
                     return data.substr(0, data.length-1)+'}';
              }
       }
       return "'attributes': {}";
};


function unloadScrollBars() {
    document.documentElement.style.overflow = 'hidden';  /* firefox, chrome */
    document.body.scroll = "no"; /* ie only */
}


function getXPathWithAttributes(ele) {
       var attr = ele.attributes;
       var data = "//*[";
       var at;
       if (attr) {
              data = "//*[";
              at ="" ;
              for ( var i = 0; i < attr.length; i++) {
                     at = attr[i];
                     if (at.specified) {
                           if(i>0) {
                                  data += " and ";
                           }
                           data += "@" + at.name + "='" + at.value + "'";
                     }
              }
              data += "]";
       }
       return data;
}

function getPathTo(element) {
       var ele = element;
       if (ele.tagName == "HTML"){
              return "HTML";
       } else if(ele.parentNode === null || ele.parentNode === 'undefined') {
              return getXPathWithAttributes(ele);
       }

       var ix = 0;
       if (ele.parentNode) {
              var siblings = ele.parentNode.childNodes;
              for ( var i = 0; i < siblings.length; i++) {
                     var sibling = siblings[i];
                     if (sibling === ele)
                           return (ele.parentNode ? getPathTo(ele.parentNode)
                                         : "")
                                         + '/' + ele.tagName + '[' + (ix + 1) + ']';
                     if (sibling.nodeType === 1 && sibling.tagName === ele.tagName)
                           ix++;
              }
       }
}

function getPosition(element) {
    var x= 0, y= 0;
    while (element) {
        x+= element.offsetLeft;
        y+= element.offsetTop;
        element= element.offsetParent;
    }
   
    return {"x": x, "y": y};
}

function getStyle(oElm, strCssRule){
       var strValue = "";
       if(document.defaultView && document.defaultView.getComputedStyle && oElm.nodeName!="#comment"){
              strValue = document.defaultView.getComputedStyle(oElm, "").getPropertyValue(strCssRule);
              }
       else if(oElm.currentStyle){
              strCssRule = strCssRule.replace(/\-(\w)/g, function (strMatch, p1){
                     return p1.toUpperCase();
              });
              strValue = oElm.currentStyle[strCssRule];
       }
       return strValue;
}

function getTextSize(element){
       if(window.getComputedStyle){
              return window.getComputedStyle(element, null).getPropertyValue('font-size');
       }else{
              var fSize=getCurrentPixelStyle(element,'fontSize');
              return fSize;
       }
}
function getCurrentPixelStyle(elem, prop) {
         var value = elem.currentStyle[prop] || 0;
         var leftCopy = elem.style.left;
         var runtimeLeftCopy = elem.runtimeStyle.left;
         elem.runtimeStyle.left = elem.currentStyle.left;
         elem.style.left = (prop === "fontSize") ? "1em" : value;
         value = elem.style.pixelLeft + "px";
         elem.style.left = leftCopy;
         elem.runtimeStyle.left = runtimeLeftCopy;

         return value;
       }
function isVisible(node){
       if(node.nodeType!=1){
              return 0;
       }
       else if(node.nodeType==1){ 
              var style_opacity = getStyle(node,"opacity");
              var style_visiblity = getStyle(node,"visibility");
              var style_display = getStyle(node,"display");
              /*The check below is for IE*/
              if(typeof(stye_opacity)=='undefined'){
                     style_opacity = getStyle(node,"filter");
                     /*Comes back with nothing since its a layout element */
                     if(style_opacity.length==0){
                           style_opacity=100;
                     }else{
                            style_opacity=style_opacity.substring((style_opacity.indexOf("=")+1),(style_opacity.length-1));
                     }
              }
              if((style_opacity!='0') && (style_visiblity != 'hidden') && (style_display != 'none') && (style_visiblity != 'collapse')){
                     return 1;
              }else{
                     return 0;
              }
       }
       else{
              return 0;
       }
       
}
function getFrameForDocument(document) {
    var w= document.defaultView || document.parentWindow;
    var frames= w.parent.document.querySelectorAll('iframe,frame');;
    for (var i= frames.length; i-->0;) {
        var frame= frames[i];
        try {
            var d= frame.contentDocument || frame.contentWindow.document;
            if (d===document)
                return [frame,i];
        } catch(e) {}
    }
}
	
init();
