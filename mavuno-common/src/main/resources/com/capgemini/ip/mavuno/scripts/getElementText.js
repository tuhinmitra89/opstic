 var text="";
 if(arguments[0].innerText || arguments[0].textContent){
	  if(arguments[0].textContent){
		  text = arguments[0].textContent;
	  }else if(arguments[0].innerText){
		  text = arguments[0].innerText;
	  }
 }               
 if(text){
     text =  encodeURIComponent(text.replace(/^\s+|\s+$/gm,''));
 }
return text;