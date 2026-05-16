var elementIdForSelinium = "";
var selenium_scrollHeight = 0;
var selenium_scrollTop = 0;
var selenium_clientHeight = 0;
var selenium_parameterMap = {};
function getScrollValues() {
	var check = "";
	var selenium_javascript = elementIdForSelinium;
	var selenium_elementcheck = elementIdForSelinium;
	var k = 0;
	do {
		if (selenium_elementcheck.style.overflow !== "") {
			break;
		} else {
			selenium_javascript = selenium_javascript.parentNode;
			check = selenium_javascript.style.overflow;
			k++;
		}
	} while (check === "");
	selenium_parameterMap.k = k--;
	selenium_parameterMap.selenium_clientHeight = selenium_javascript.parentNode.clientHeight;
	selenium_parameterMap.selenium_scrollHeight = selenium_javascript.scrollHeight;
	selenium_parameterMap.selenium_scrollTop = selenium_javascript.scrollTop;
}
