function inject(){
	if(!document.getElementById("mavunoRecHid")){
		var script = document.createElement("input");
		script.setAttribute("type","hidden");
		script.setAttribute("id","mavunoRecHid");
		script.setAttribute("value","");
		document.body.appendChild(script);
			
	}
	if(!document.getElementById("stpRecHid")){
		var script = document.createElement("input");
		script.setAttribute("type","hidden");
		script.setAttribute("id","stpRecHid");
		script.setAttribute("value","");
		document.body.appendChild(script);
			
	} 	
	if(!document.getElementById("highlight")){
		var script = document.createElement("input");
		script.setAttribute("type","hidden");
		script.setAttribute("id","highlight");
		script.setAttribute("value","");
		document.body.appendChild(script);
			
	} 
}
inject();