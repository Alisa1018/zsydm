<%@ page contentType="image/jpeg" import="java.awt.*, java.awt.image.*,java.util.*,javax.imageio.*" %>
<%!
  Color getRandColor(int fc, int bc) { // 方法：返回一个RGB颜色对象
    Random random = new Random(); // 创建一个随机数对象
    if (fc > 255) fc = 255;
    if (bc > 255) bc = 255;
    int r = fc + random.nextInt(bc - fc); // 随机产生某个范围区域的整数
    int g = fc + random.nextInt(bc - fc);
    int b = fc + random.nextInt(bc - fc);
    return new Color(r, g, b);
  }
%>
<%
  out.clear(); // 输出流out对象，清楚缓存区，缓冲区用来缓存即将输出到页面的数
  response.setHeader("Pragma", "No-cache"); // 设置响应头参数
  response.setHeader("Cache-Control", "no-cache"); // 设置响应头参数
  response.setDateHeader("Expires", 0); // 设置响应头
  int width = 64, height = 22; // 设置验证码图片的高度和宽度
  BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB); //BufferedImage
  // 是Image的其实现类,是一个带缓冲区图像类，主要作用是将一幅图片加载到内存中
  Graphics g = image.getGraphics(); // java中的Graphics类提供基本的几何图形绘制方法
  Random random = new Random();
  g.setColor(getRandColor(200, 250)); // 获取一个随机的颜色
  g.fillRect(0, 0, width, height); // 预定的颜色填充一个矩形
  g.setFont(new Font("Times New Roman", Font.PLAIN, 18)); // 设置图形中字体
  g.setColor(getRandColor(160, 200));
  for (int i = 0; i < 200; i++) { // 随机画200条线
    int x = random.nextInt(width); // 随机产生某个范围区域的整数：x起始坐标
    int y = random.nextInt(height); // 随机产生某个范围区域的整数：y起始坐标
    int xl = random.nextInt(12); // 随机产生一个1-12之间的数，x起始坐标+x1 作为x的终点坐标
    int yl = random.nextInt(12);
    g.drawLine(x, y, x + xl, y + yl); // 画一条线
  }
  String code = ""; // 验证码字符串
  for (int i = 0; i < 4; i++) {
    String rand = String.valueOf(random.nextInt(10)); // 随机一位数字，转换为字符
		code += rand; // 拼接为字符串
    g.setColor(new Color(20 + random.nextInt(110), 20 + random.nextInt(110), 20 + random.nextInt(110))); // 图形设置一个随机颜色
    g.drawString(rand, 14 * i + 7, 18); // 将字符画在图形中，指定了起始位置坐标
  }
  session.setAttribute("code", code); // 将生成的验证码字符串存入当前会话中
  g.dispose(); // dispose()方法关闭占用的部分资源
  ImageIO.write(image, "JPEG", response.getOutputStream()); // Java Image I/O API 的主要包。使用 ImageIO 类的静态方法可以执行许多常见的图像 I/O 操作
  // 将创建的图片写入到response响应对象的输入流中
%>