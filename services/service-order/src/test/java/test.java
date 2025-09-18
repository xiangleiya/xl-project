import org.junit.Test;
import org.locationtech.proj4j.*;

public class test {

    // 定义源坐标系参数 (CGCS2000 3度带31带)
    private static final String CGCS2000_ZONE31 =
            "+proj=tmerc +lat_0=28 +lon_0=109 +k=1.0002 +x_0=3103000 +y_0=36600000 +ellps=GRS80 +units=m";

    // 定义目标坐标系 (WGS84 经纬度)
    private static final String WGS84_PARAMS =
            "+proj=longlat +datum=WGS84 +no_defs";

    @Test
    public void sout() {
        // 输入投影坐标 (东距, 北距) - 示例值
        double easting = 3104627.311;  // 东距（包含带号）
        double northing = 36609681.639;   // 北距（需实际值）

        CRSFactory crsFactory = new CRSFactory();

        // 1. 创建坐标系转换器
        // 使用参数创建坐标系，避免文件访问
        CoordinateReferenceSystem srcCrs = crsFactory.createFromParameters("CGCS2000", CGCS2000_ZONE31);
        CoordinateReferenceSystem dstCrs = crsFactory.createFromParameters("WGS84", WGS84_PARAMS);

        CoordinateTransform transform = new CoordinateTransformFactory().createTransform(srcCrs, dstCrs);

        // 2. 执行坐标转换
        ProjCoordinate srcCoord = new ProjCoordinate(easting, northing);
        ProjCoordinate dstCoord = new ProjCoordinate();
        transform.transform(srcCoord, dstCoord);

        // 3. 将十进制度转换为度分秒
        String lonDMS = toDMS(dstCoord.x, true);
        String latDMS = toDMS(dstCoord.y, false);

        System.out.println("经度: " + lonDMS);
        System.out.println("纬度: " + latDMS);
    }

    // 十进制度 → 度分秒转换
    private static String toDMS(double decimalDegrees, boolean isLongitude) {
        int sign = decimalDegrees < 0 ? -1 : 1;
        double absDeg = Math.abs(decimalDegrees);

        int degrees = (int) absDeg;
        double fractional = (absDeg - degrees) * 60;
        int minutes = (int) fractional;
        double seconds = (fractional - minutes) * 60;

        // 处理秒的小数部分
        seconds = Math.round(seconds * 1000) / 1000.0;

        // 确定方向标识
        String direction;
        if (isLongitude) {
            direction = (sign > 0) ? "E" : "W";
        } else {
            direction = (sign > 0) ? "N" : "S";
        }

        return String.format("%d°%02d'%06.3f\"%s", degrees, minutes, seconds, direction);
    }
}
