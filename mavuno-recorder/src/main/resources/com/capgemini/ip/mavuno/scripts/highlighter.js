 var prev;
 var prevOutline="";
 var highlight="";
 var outln = "outline : 2px solid #800000 !important;";
 
function removeborder(){
	 if (prev) {           
		 var attr = prev.getAttribute("style").substring(outln.length);				
		 prev.setAttribute("style", attr);
		 prev = undefined;
	}	
 }

function handler(event) {
	if(highlight === ""){
		var targetElement ;
		event = event || window.event;
		if(event != null){		
			targetElement = event.target || event.srcElement;
			if (targetElement === document.body || (prev && prev === targetElement)) {		
				if(prev && prev.style){					
					var attr = prev.getAttribute("style").substring(outln.length);				
					prev.setAttribute("style", attr);
					prev = undefined;
				}
				return;
			}
			if (prev) {
				var attr = prev.getAttribute("style").substring(outln.length);				
				prev.setAttribute("style", attr);
				prev = undefined;
			}

			if (targetElement) {		  
				prev = targetElement;
				var attr = prev.getAttribute("style");
				if(attr != null && attr.length >0){
					var attr = outln+attr; 
				}else{
					var attr = outln; 
				}
				var attr = outln+prev.getAttribute("style"); 
				prev.setAttribute("style", attr);
			}
		}
	}else{
		removeborder();
	}
}

function highlighter(){  	
	inputWatch = watchFieldTe("highlight");
	if(document.addEventListener){
		document.body.addEventListener("mouseover", handler, false);
		document.addEventListener("mouseout", removeborder, false);
	}else{
		document.body.attachEvent("onmouseover", handler);
		document.attachEvent("onmouseout", removeborder);
	}
	
 	var element_frame=document.getElementsByTagName('iframe');
	var element_frame_temp = document.getElementsByTagName('frame');	
	if(element_frame== null)	{
		 element_frame =[];
	}
	if(element_frame_temp != null && element_frame_temp.length > 0){		
		for(var i = 0; i < element_frame_temp.length; i++){
			element_frame.push(element_frame_temp[i]);
		}
	}
 	
	for(var i = 0; i < element_frame.length; i++){
		try{
				var iFrameDocument = element_frame[i].contentDocument || element_frame[i].contentWindow.document;
				if(iFrameDocument){
					if(iFrameDocument.addEventListener){
						iFrameDocument.body.addEventListener("mouseover", handler, false);
						iFrameDocument.addEventListener("mouseout", removeborder, false);
					}else{
						iFrameDocument.attachEvent("onmouseout", removeborder);
						iFrameDocument.body.attachEvent("onmouseover", handler);
					}
				}
		}catch(e){
			console.log(e.message);
		}
	}
}

function detachHighlighterEvent(){ 
	if(document.removeEventListener){
		document.body.removeEventListener("mouseover", handler, false);
		document.removeEventListener("mouseout", removeborder, false);
	}else if(iFrameDocument.detachEvent){
		document.body.attachEvent("onmouseover", handler);
		document.attachEvent("onmouseout", removeborder);
	}else {
		 document.body.removeAttribute("mouseover");
		 document.removeAttribute("onmouseout");
	}
	
 	var element_frame=document.getElementsByTagName('iframe');
	var element_frame_temp = document.getElementsByTagName('frame');	
	if(element_frame== null)	{
		 element_frame =[];
	}
	if(element_frame_temp != null && element_frame_temp.length > 0){		
		for(var i = 0; i < element_frame_temp.length; i++){
			element_frame.push(element_frame_temp[i]);
		}
	}
 	
	for(var i = 0; i < element_frame.length; i++){
		try{
				var iFrameDocument = element_frame[i].contentDocument || element_frame[i].contentWindow.document;
				if(iFrameDocument){
					if(iFrameDocument.removeEventListener){
						iFrameDocument.body.removeEventListener("mouseover", handler, false);
						iFrameDocument.removeEventListener("mouseout", removeborder, false);
					}else if(iFrameDocument.detachEvent){
						iFrameDocument.attachEvent("onmouseout", handler);
						iFrameDocument.body.attachEvent("onmouseover", removeborder);
					}else {
						iFrameDocument.body.removeAttribute("mouseover");
						iFrameDocument.removeAttribute("onmouseout");
					}
				}
		}catch(e){
			console.log(e.message);
		}
	}
}

function watchFieldTe(fieldId) {
	var previousVal = null;
	return setInterval(function() {
		var field = document.getElementById(fieldId);
		if(field != null){
			var newValue = field.value;
				if (newValue == "stop") {
					detachHighlighterEvent();
					highlight ='stop';
				}
			}}, 1000);	
}

highlighter();
