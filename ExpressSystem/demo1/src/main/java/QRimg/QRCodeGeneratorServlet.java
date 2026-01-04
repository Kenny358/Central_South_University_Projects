package QRimg;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

@WebServlet("/generateQRCode")
public class QRCodeGeneratorServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 获取表中的数据（你的数据库操作逻辑）
        String expressId = "12345";
        String userName = "John Doe";
        String phone = "123-456-7890";
        String address = "123 Main St, City";
        String deliveryType = "Express";
        String deliveryStatus = "Pending";

        // 构建包含表中数据的文本
        String data = "ID: " + expressId + "\n"
                + "User: " + userName + "\n"
                + "Phone: " + phone + "\n"
                + "Address: " + address + "\n"
                + "Delivery Type: " + deliveryType + "\n"
                + "Status: " + deliveryStatus;

        // 生成二维码并将其写入输出流
        response.setContentType("image/png");
        OutputStream outputStream = response.getOutputStream();
        generateQRCode(outputStream, data);
        outputStream.close();
    }

    private void generateQRCode(OutputStream outputStream, String data) throws IOException {
        int width = 300;
        int height = 300;

        Map<com.google.zxing.EncodeHintType, Object> hints = new HashMap<>();
        hints.put(com.google.zxing.EncodeHintType.CHARACTER_SET, "UTF-8");

        try {
            BitMatrix bitMatrix = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, width, height, hints);
            MatrixToImageWriter.writeToStream(bitMatrix, "png", outputStream);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }
}

