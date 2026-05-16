try{
	arguments[0].blur();
	var evt='blur';
	if( document.createEvent ) {
       var evObj = document.createEvent('MouseEvents');
       evObj.initEvent( evt, true, false );
       arguments[0].dispatchEvent( evObj );
     }
      else if( document.createEventObject ) {
       var evObj = document.createEventObject();
       arguments[0].fireEvent( 'on' + evt, evObj );
     } 
	if(document.activeElement === arguments[0]){
		return false;
	}
	else{
		return true;
	}
	}catch(e){
		return false;
}