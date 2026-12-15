<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	
	function registerBookForm(){
		console.log('registerBookForm()');
		
		let form = document.register_book_form;
		if (form.b_name.value === '') {
			alert('Input book name!!');
			form.b_name.focus();
			
		} else if (form.b_author.value === '') {
			alert('Input book author!!');
			form.b_author.focus();
			
		} else {
			form.submit();
		}
	}
	

</script>