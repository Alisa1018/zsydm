$(function () {
	$("#left-nav ul li").each(function () {
		$(this).attr("class", $(this).text() == $("#nav-title").text() ? "on" : "");
	});
});