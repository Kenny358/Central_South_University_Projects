/*------------------------------------------------------------------------------------------------*/
			//轮播图
			var slideIndex = 1;
			showSlides(slideIndex);

			// 推进或后退图片
			function plusSlides(n) {
			  showSlides(slideIndex += n);
			}

			// 点击小圆点跳转到对应图片
			function currentSlide(n) {
			  showSlides(slideIndex = n);
			}

			function showSlides(n){
				var i=0;
				var slides=document.getElementsByClassName("banner-image");
				var dots=document.getElementsByClassName("dot");
				
				// 当前图片超过总数量，重新开始循环
				if(n>slides.length){
					slideIndex=1;
				}
				if(n<1){
					slideIndex=slides.length;
				}
				
				// 隐藏所有的幻灯片
				for(i=0;i<slides.length;i++){
					slides[i].style.display="none";
				}
				
				// 清除所有小圆点的激活状态
				for(i=0;i<dots.length;i++){
					dots[i].className=dots[i].className.replace("active-dot","");
				}
				
				// 显示当前幻灯片和对应的小圆点
				slides[slideIndex-1].style.display = "block"; 
				slides[slideIndex-1].style.zindex = "1";
				dots[slideIndex-1].className += " active-dot";
			}
			
			// 允许幻灯片间自动轮播
			var slideAuto = setInterval(function() { plusSlides(1) }, 3000);

			// 当鼠标移动到幻灯片上时停止自动轮播，离开时重新开始轮播
			var slideshow = document.querySelector(".slideshow");
			slideshow.addEventListener("mouseenter", function() {
			  clearInterval(slideAuto);
			});

			slideshow.addEventListener("mouseleave", function() {
			  slideAuto = setInterval(function() { plusSlides(1) }, 3000);
			});
/*------------------------------------------------------------------------------------------------*/
			//子界面展示
			const navbar = document.querySelectorAll('.navbar');
			const submenu = document.querySelectorAll('.submenu');
			for(let i=0;i<submenu.length;i++){
				navbar[i].addEventListener('mouseenter', function() {
				  submenu[i].style.display = 'block';
				});
				
				navbar[i].addEventListener('mouseleave', function() {
				  submenu[i].style.display = 'none';
				});
			}
/*------------------------------------------------------------------------------------------------*/
			//返回顶部按钮
			window.addEventListener('scroll', function() {
			  var backToTopBtn = document.getElementById('backToTopBtn');
			  if (document.body.scrollTop > 20 || document.documentElement.scrollTop > 20) {
			    backToTopBtn.style.display = 'block';
			  } else {
			    backToTopBtn.style.display = 'none';
			  }
			});
			
			function scrollToTop() {
			  window.scrollTo({
			    top: 0,
			    behavior: 'smooth'
			  });
			}
			
			var backToTopBtn = document.getElementById('backToTopBtn');
			backToTopBtn.addEventListener('click', scrollToTop);
/*------------------------------------------------------------------------------------------------*/
			//页面下滑导航栏图片缩小
			window.addEventListener('scroll', function() {
			  var image = document.getElementById('myImage');
			  
			  if (window.scrollY > 0) {
			    image.classList.add('shrink');
			  } else {
			    image.classList.remove('shrink');
			  }
			});
			
		
/*------------------------------------------------------------------------------------------------*/
			//顶部导航栏子页面
			const navLink7 = document.querySelectorAll('.nav-link');
			const subPage = navLink7.querySelectorAll('.sub-page');
			for(let i=0;i<submenu.length;i++){
			navLink7[i].addEventListener('mouseenter',function(){
				subPage[i].style.display = 'block';
			});
			
			navLink7[i].addEventListener('mouseleave', function(){
			  subPage[i].style.display = 'none';
			});
			}