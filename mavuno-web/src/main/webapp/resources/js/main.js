$(document).load(function(){


});


$(document).ready(function(){
 $('#loginForm').hide();  

 $('#loginButton').click(function(){
 $("#loginForm").addClass("active");
 var id=   $("#username").val();
 var pass= $("#password").val();
  if(id =="admin" && pass =="admin"){
 $("#loginForm").hide();
 $("#login").hide();
 
  $("#header").append('<button id="logOFF" data-role="button" data-inline="true" data-mini="true" data-theme="b">LogOFF</button>');
  $("#header").append('<label style="margin-left:30%;">welcome</label>'+"-"+ id);
 
  }   
 
 });
$('#tabs li').click(function(){
 var $this = $(this);
 /* alert('Text ' + $this.text() + 'Index ' + $this.index()); */
 
 if($this.text()=="Home"){
  $("#home").load('home.html');

 }
 else if($this.text()=="Recording"){
   $("#home").load('recording.html');

 }
else if($this.text()=="Execution"){
   
   $("#home").load('execution.html');

 }
 else if($this.text()=="Results"){
 
  $("#home").load('dashbord.html');
  
 } 
 });
  
 
  
 });


