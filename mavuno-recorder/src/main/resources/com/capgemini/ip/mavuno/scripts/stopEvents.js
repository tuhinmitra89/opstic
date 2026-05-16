var inputWatch;
var elems = [];
var iFrameElems=[];
var status =  "false";
var oldDocumentSize;
var eventsDetached = false;
var acceptedAttributes = ["name", "id", "value"];

if (!Array.prototype.indexOf) {
  Array.prototype.indexOf = function(searchElement, fromIndex) {
  var k; 
  if (this == null) {
      throw new TypeError('"this" is null or not defined');
    }

  var O = Object(this);
  var len = O.length >>> 0;
  
    if (len === 0) {
      return -1;
    }

    var n = +fromIndex || 0;

    if (Math.abs(n) === Infinity) {
      n = 0;
    }

    if (n >= len) {
      return -1;
    }

    k = Math.max(n >= 0 ? n : len - Math.abs(n), 0);

    while (k < len) {
      if (k in O && O[k] === searchElement) {
        return k;
      }
      k++;
    }
    return -1;
  };
}

function attachEvent() {
	var newDocumentSize = document.body.innerHTML.length;
	if(oldDocumentSize != newDocumentSize){
		oldDocumentSize = newDocumentSize;
		inputWatch = null;
		if(status === "false"){
			var attach = true;
			attachDetachClickEventToRootDocument(attach);
			attachDetachEventToIFrameElements(attach);
			attachDetachEventToNonIFrameElements(attach);
			inputWatch = watchField("stpRecHid");
			status = "true";
		}else{
			alert("Please wait for previous recording to be executed !");
		}
		status = "false";
	} 
	
}

function detachEvent() {
	if(!eventsDetached) {		
		var attach = false;
		attachDetachClickEventToRootDocument(attach);
		attachDetachEventToIFrameElements(attach);
		attachDetachEventToNonIFrameElements(attach);
		elems = [];
		inputWatch = null;
		eventsDetached = true;
	}
}

function attachDetachClickEventToRootDocument(attach) {
	if (document.addEventListener) {
		if(attach) {
			document.addEventListener("mouseup", stopEventForMouseUp);
			document.addEventListener("click", stopEventForClick);
			document.addEventListener("contextmenu", contextmenuClick);
		} else {
			document.removeEventListener("mouseup", stopEventForMouseUp);
			document.removeEventListener("click", stopEventForClick);
			document.removeEventListener("contextmenu", contextmenuClick);
		}
	} else if (document.attachEvent) {
		if(attach) {
			document.attachEvent('onmouseup', stopEventForMouseUp);
			document.attachEvent('onclick', stopEventForClick);
		} else {
			document.detachEvent('onmouseup', stopEventForMouseUp);
			document.detachEvent('onclick', stopEventForClick);
		}
	}
}

function attachDetachClickEventToElement(element, attach) {
	if (document.addEventListener) {
		if(attach){
			element.addEventListener("mouseup", stopEventForMouseUp);
			element.addEventListener("click", stopEventForClick);
			element.addEventListener("contextmenu", contextmenuClick);
		} else {
			element.removeEventListener("mouseup", stopEventForMouseUp);
			element.removeEventListener("click", stopEventForClick);
			element.removeEventListener("contextmenu", contextmenuClick);
		}
	} else if (document.attachEvent) {
		if(attach) {
			element.attachEvent('onmouseup', stopEventForMouseUp);
			element.attachEvent('onclick', stopEventForClick);
		} else {
			element.detachEvent('onmouseup', stopEventForMouseUp);
			element.detachEvent('onclick', stopEventForClick);
		}
	}
}

function attachDetachEventToIFrameElements(attach) {
	if(attach){
    	var element_frame=document.querySelectorAll('iframe,frame');
    	for(var i = 0; i < element_frame.length; i++){
	    		var iFrameEle = element_frame[i];
	    		var frameElems = "";
	    		try{
					if(iFrameEle.contentDocument != null && iFrameEle.contentDocument) {
						frameElems = iFrameEle.contentDocument.getElementsByTagName("*");
					} else {
						frameElems = iFrameEle.contentWindow.document.getElementsByTagName("*");
					}
		 			for(var m = 0; m < frameElems.length; m++){
						if(iFrameElems.indexOf(frameElems[m]) < 0){
							iFrameElems.push(frameElems[m]);
							appendEventToInlineEvents(frameElems[m]);
							attachDetachClickEventToElement(frameElems[m], attach);
						}
					}
    		}catch(e) {
				
    		}
    	}
	} else {
		if(iFrameElems && iFrameElems.length > 0){
			for(var i = 0; i < iFrameElems.length; i++){
				if(iFrameElems[i]){
					removeEventFromInlineEvents(iFrameElems[i]);
					attachDetachClickEventToElement(iFrameElems[i], attach);
				}
			}
		}
	}
}

function attachDetachEventToNonIFrameElements(attach) {
	if(attach) {
		var tempElems = document.getElementsByTagName("*");
		for(var i = 0; i < tempElems.length; i++){
			if(elems.indexOf(tempElems[i]) < 0){
				elems.push(tempElems[i]);
				appendEventToInlineEvents(elems[i]);
				attachDetachClickEventToElement(elems[i], attach);
			}
		}
	} else {
		if(elems && elems.length > 0){
			for(var i = 0; i < elems.length; i++){
				if(elems[i]){
					removeEventFromInlineEvents(elems[i]);
					attachDetachClickEventToElement(elems[i], attach);
				}
			}
		}
	}
}

function appendEventToInlineEvents(ele){
		var eleAttr = ele.attributes;		
		if(eleAttr != null && ele.tagName.toLowerCase() !== 'body'){		
			for(var i=0; i<eleAttr.length;i++){	
				if(eleAttr[i] != null){
					var fetched_event = eleAttr[i].name;			 
					var fetched_value = eleAttr[i].value;
					if (fetched_event.substring(0, 2) == 'on') {				
						fetched_value = fetched_value.replace('stopEventForMouseUp();stopEventForClick();','');
						ele.setAttribute(fetched_event,'stopEventForMouseUp();stopEventForClick();' + fetched_value);
					}
				}
			}
		}
}

function removeEventFromInlineEvents(ele){
	var eleAttr = ele.attributes;
	for(var i=0; i<eleAttr.length;i++){
		var fetched_event = eleAttr[i].name;
		var fetched_value = eleAttr[i].value;
 		if (fetched_event.substring(0, 2) == 'on') {
			fetched_value = fetched_value.replace('stopEventForMouseUp();stopEventForClick();','');
			ele.setAttribute(fetched_event,fetched_value);
		}
	}	
	
}

function watchField(fieldId) {
	var previousVal = null;
	return setInterval(function() {
		var field = document.getElementById(fieldId);
		if(field != null){
			var newValue = field.value;
				if (newValue == "stop") {
					detachEvent();
				}
			}}, 1000);
}

function stopEventForMouseUp(e) {
	e = e || window.event;
	stopEvent(e);
	attachEvent();
	return false;
}

function stopEventForClick(e) {
	e = e || window.event;
	if (e.stopPropagation) {
		e.stopPropagation();
		e.preventDefault();
	} else {
		e.cancelBubble = true;
		e.returnValue = false;
	}
	return false;
}

function contextmenuClick(e){
	e = e || window.event;
	if (e.stopPropagation) {
		e.stopPropagation();
		e.preventDefault();
	} else {
		e.cancelBubble = true;
		e.returnValue = false;
	}
	stopEvent(e);
	return false;
}

function stopEvent(e) {
	var relPathVal="";
	var ele = getTarget(e);
	var childrenCount = getChildCount(ele);	
	var position = getPosition(ele);
	var value = "\'\'";
	var tagName = "\'" + ele.tagName + "\'";
	if(ele.tagName.toLowerCase() == 'option' && ele.parentNode.tagName.toLowerCase() == 'select'){
		var id = (ele.parentNode.id && ele.parentNode.id != null && ele.parentNode.id.length > 0) ? ele.parentNode.id
				: "\' \' ";
		var name = (ele.parentNode.name && ele.parentNode.name != null && ele.parentNode.name.length > 0) ? ele.parentNode.name
				: "\' \' ";
	}else{
		var id = (ele.id && ele.id != null && ele.id.length > 0) ? ele.id
				: "\' \' ";
		var name = (ele.name && ele.name != null && ele.name.length > 0) ? ele.name
				: "\' \' ";
	}	
	var attributes = getAttributes(ele);
	var text = getText(ele);
	var type = getType(ele);
	var absPathVal =  getPathTo(ele);
	absPathVal = removeSpan(ele,absPathVal);
	absPathVal = removeOption(ele,absPathVal);
	
	relPathVal =  getRelativeXPath(ele,0);
	relPathVal = removeSpan(ele,relPathVal);
	relPathVal = removeOption(ele,relPathVal);
	
	var textXpath = getTextXpath(ele);
			
	if(ele.ownerDocument !== document) {
		var ele_frame=getFrameForDocument(ele.ownerDocument);
		var absIFramePath=getPathTo(ele_frame[0]);
		absPathVal="IFRAME("+"xpath="+absIFramePath+")~"+absPathVal;		
		var relIFramePath=getRelativeXPath(ele_frame[0], 0);
		relPathVal = "IFRAME("+"xpath="+relIFramePath+")~"+relPathVal;				
	}	
	
	var pathVal = absPathVal;
	if(absPathVal != relPathVal && relPathVal!== undefined && relPathVal.length > 0) {
		
			pathVal = absPathVal + "mavunoxpathdivider" + relPathVal;
		
		
	}	
	var classValue = ele.getAttribute('class');
	var eventCapture = '{"position": {"x":' + position.x + ' , "y":'
			+ position.y + '},"dimension": {"w":' + ele.offsetWidth + ', "h":'
			+ ele.offsetHeight + '}, "text": "' + text + '", "class": "' + classValue + '", "type": "' + type + '", "path": "' + pathVal + '", "id": "' + id + '", "name": "' + name + '","tagName": ' + tagName
			+ ', "children": ' + childrenCount
			+ ', "value": ' + value + ',' + attributes + '}';
	document.getElementById("mavunoRecHid").value = eventCapture;
}

function getChildCount(element){
	var ele = element;
	var count = 0;
	if(ele.children){
	 count = ele.children.length;
	}
	return count;
}
function getTarget(evt) {
	var targetElement ;
	evt = evt || window.event;
	if(evt != null){
		 targetElement = evt.target || evt.srcElement;
	}
	return targetElement;
}

function getXPathWithAttributes(ele) {
	var attr = ele.attributes;
	if (attr) {
		var data = "//*[";
		for ( var i = 0; i < attr.length; i++) {
			var at = attr[i];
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

function getRelativeXPathIfIdExists(ele) {
	var attr = ele.attributes;
	var idFound = false;
	var j = 0;	
	if (attr) {
		var data = "//*[";
		for ( var i = 0; i < attr.length; i++) {
			var at = attr[i];
			for(var k =0; k<acceptedAttributes.length; k++){
				var accattr =  acceptedAttributes[k];
				if(at.name == accattr) {
					if (at.specified) {
						if(i>0 && j>0) {
							data += " and ";
						}
						j = 1;
						data += "@" + at.name + "='" + at.value + "'";
					}
					break;
				}
			}
			if(at.name == "id" || at.name == "ID") {
				idFound = true;
			}
		}
		data += "]";
	}
	if(idFound && data != '//*[]') {
		return data;
	} else {
		return "";
	}
}

function getRelativeXPath(element, cntr) {
	var ele = element;
	var relativeXPath = "";
	if(cntr > 0) {
		relativeXPath = getRelativeXPathIfIdExists(ele);
	}
	if(relativeXPath != null && relativeXPath.length > 0) {
		return relativeXPath;
	} else if (ele.tagName == "HTML"){
		return "HTML";
	}

	var ix = 0;
	if (ele.parentNode) {
		var siblings = ele.parentNode.childNodes;
		for ( var i = 0; i < siblings.length; i++) {
			var sibling = siblings[i];
			if (sibling === ele)
				return (ele.parentNode ? getRelativeXPath(ele.parentNode, cntr+1)
						: "")
						+ '/' + ele.tagName + '[' + (ix + 1) + ']';
			if (sibling.nodeType === 1 && sibling.tagName === ele.tagName)
				ix++;
		}
	}
}

function getPathTo(element) {
	var ele = element;
	if (ele.tagName == "HTML"){
		return "HTML";
	} else if(ele.parentNode === null || ele.parentNode === undefined) {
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
	var x = 0, y = 0;
	while (element) {
		x += element.offsetLeft;
		y += element.offsetTop;
		element = element.offsetParent;
	}

	return {
		"x" : x,
		"y" : y
	};
}

function getAttributes(ele) {
	var attr = ele.attributes;
	if (attr) {
		var data = "'attributes': {";
		for ( var i = 0; i < attr.length; i++) {
			var at = attr[i];
			if (at.specified) {
				var key = at.name;
				var val = encodeURIComponent(at.value);
				if (key.match(/[\w]+/)) {
					data += "'" + key + "':'" + val.replace(/'/g, "\\'") + "',";
				}
			}
		}
		if(ele.tagName === 'SELECT') {
			data="";
			data = "'attributes': {";
			var val = ele.options[ele.selectedIndex].text;
			var index = ele.selectedIndex;
			val = val+"-mavunoselectdivider-"+index;
			data += "'value':'" + val.replace(/'/g, "\\'") + "',";
		}else if(ele.tagName === 'OPTION') {
			data="";
			data = "'attributes': {";
			var val = ele.text;
			var index = ele.index;
			val = val+"-mavunoselectdivider-"+index;
			data += "'value':'" + val.replace(/'/g, "\\'") + "',";
		}
		if (data.charAt(data.length - 1) == ',') {
			return data.substr(0, data.length - 1) + '}';
		}
	}
	return "'attributes': {}";
}
function getFrameForDocument(document) {
	var w= document.defaultView || document.parentWindow;
    var frames= w.parent.document.querySelectorAll('iframe,frame');
    for (var i= frames.length; i-->0;) {
        var frame= frames[i];
        try {
            var d= frame.contentDocument || frame.contentWindow.document;
            if (d===document)
                return [frame,i];
        } catch(e) {
        	
        }
    }
}

function removeSpan(ele,pathVal){
if(ele.tagName.toLowerCase() == 'span' && ele.parentNode.tagName.toLowerCase() == 'button'){
		pathVal=pathVal.slice(0, pathVal.lastIndexOf("/"));
		return pathVal;
	}else{
		return pathVal;
	}
}

function removeOption(ele,pathVal){
	if(ele.tagName.toLowerCase() == 'option' && ele.parentNode.tagName.toLowerCase() == 'select'){
			pathVal=pathVal.slice(0, pathVal.lastIndexOf("/"));
			return pathVal;
		}else if(ele.tagName.toLowerCase() == 'option' && ele.parentNode.tagName.toLowerCase() == 'optgroup' && ele.parentNode.parentNode.tagName.toLowerCase() == 'select'){
			pathVal=pathVal.slice(0, pathVal.lastIndexOf("/"));
			pathVal=pathVal.slice(0, pathVal.lastIndexOf("/"));
			return pathVal;
		}else{
			return pathVal;
		}
	}
function getText(domElement){
	var text="";
	 if(domElement.innerText || domElement.textContent){
   	  if(domElement.textContent){
   		  text = domElement.textContent;
   	  }else if(domElement.innerText){
   		  text = domElement.innerText;
   	  }
     }   
	
	if(domElement.tagName.toLowerCase() == 'input' || domElement.tagName.toLowerCase() == 'textarea'){
		text = domElement.value;
	}
	if(text){
			text =  encodeURIComponent(text.replace(/^\s+|\s+$/gm,''));
	}
	return text;
}

function getType(domElement){
	var type="";
	if(domElement.type !== undefined){		
		type=domElement.type;
	}	 
	return type;
}
function getTextXpath(ele){
	var parentele=ele.parentNode;
	if(ele.tagName.toLowerCase() !== 'select' && parentele !== undefined && ele.textContent !== undefined && ele.textContent.trim().length > 0){
		return "//"+parentele.tagName+"/"+"descendant::"+ele.tagName+"[text()='"+ele.textContent.trim()+"']";
	}
	
}
attachEvent();