<%@ page language="java" pageEncoding="UTF-8"%>

<div id="foot">
	<p>
		${applicationScope.site.copy} 
		<span> | </span> 
		邮编：${site.zipcode}
		<span> | </span> 
		地址：${site.location}
	</p>
</div>