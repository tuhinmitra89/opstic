var element = "";
function scrollElementForIE(){
	var viewPortHeight = window.innerHeight || document.documentElement.clientHeight;
	var elementRect = element.getBoundingClientRect();
	var elementTopPosition = elementRect.top;
	var viewpostHalfPosition = parseInt(viewPortHeight/2);
	var scrollHeight = elementTopPosition - viewpostHalfPosition;
	window.scrollTo(0,scrollHeight);
}
