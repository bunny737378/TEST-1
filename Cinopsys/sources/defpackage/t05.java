package defpackage;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public final class t05 {
    public static final byte[] A;
    public static final byte[] B;
    public static final String[] C;
    public static final int[] D;
    public static final byte[] E;
    public static final q05 F;
    public static final q05[][] G;
    public static final q05[] H;
    public static final HashMap[] I;
    public static final HashMap[] J;
    public static final Set K;
    public static final HashMap L;
    public static final Charset M;
    public static final byte[] N;
    public static final byte[] O;
    public static final boolean m = Log.isLoggable("ExifInterface", 3);
    public static final int[] n;
    public static final int[] o;
    public static final byte[] p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public final FileDescriptor a;
    public int b;
    public final boolean c;
    public final HashMap[] d;
    public final HashSet e;
    public ByteOrder f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public p05 l;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        n = new int[]{8, 8, 8};
        o = new int[]{8};
        p = new byte[]{-1, -40, -1};
        q = new byte[]{102, 116, 121, 112};
        r = new byte[]{109, 105, 102, 49};
        s = new byte[]{104, 101, 105, 99};
        t = new byte[]{97, 118, 105, 102};
        u = new byte[]{97, 118, 105, 115};
        v = new byte[]{79, 76, 89, 77, 80, 0};
        w = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        x = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        y = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        z = new byte[]{82, 73, 70, 70};
        A = new byte[]{87, 69, 66, 80};
        B = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        C = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        D = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        E = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        q05[] q05VarArr = {new q05(254, 4, "NewSubfileType"), new q05(255, 4, "SubfileType"), new q05(256, 3, 4, "ImageWidth"), new q05(257, 3, 4, "ImageLength"), new q05(258, 3, "BitsPerSample"), new q05(259, 3, "Compression"), new q05(262, 3, "PhotometricInterpretation"), new q05(270, 2, "ImageDescription"), new q05(271, 2, "Make"), new q05(272, 2, "Model"), new q05(273, 3, 4, "StripOffsets"), new q05(274, 3, "Orientation"), new q05(277, 3, "SamplesPerPixel"), new q05(278, 3, 4, "RowsPerStrip"), new q05(279, 3, 4, "StripByteCounts"), new q05(282, 5, "XResolution"), new q05(283, 5, "YResolution"), new q05(284, 3, "PlanarConfiguration"), new q05(296, 3, "ResolutionUnit"), new q05(301, 3, "TransferFunction"), new q05(305, 2, "Software"), new q05(306, 2, "DateTime"), new q05(315, 2, "Artist"), new q05(318, 5, "WhitePoint"), new q05(319, 5, "PrimaryChromaticities"), new q05(330, 4, "SubIFDPointer"), new q05(513, 4, "JPEGInterchangeFormat"), new q05(514, 4, "JPEGInterchangeFormatLength"), new q05(529, 5, "YCbCrCoefficients"), new q05(530, 3, "YCbCrSubSampling"), new q05(531, 3, "YCbCrPositioning"), new q05(532, 5, "ReferenceBlackWhite"), new q05(33432, 2, "Copyright"), new q05(34665, 4, "ExifIFDPointer"), new q05(34853, 4, "GPSInfoIFDPointer"), new q05(4, 4, "SensorTopBorder"), new q05(5, 4, "SensorLeftBorder"), new q05(6, 4, "SensorBottomBorder"), new q05(7, 4, "SensorRightBorder"), new q05(23, 3, "ISO"), new q05(46, 7, "JpgFromRaw"), new q05(700, 1, "Xmp")};
        q05[] q05VarArr2 = {new q05(33434, 5, "ExposureTime"), new q05(33437, 5, "FNumber"), new q05(34850, 3, "ExposureProgram"), new q05(34852, 2, "SpectralSensitivity"), new q05(34855, 3, "PhotographicSensitivity"), new q05(34856, 7, "OECF"), new q05(34864, 3, "SensitivityType"), new q05(34865, 4, "StandardOutputSensitivity"), new q05(34866, 4, "RecommendedExposureIndex"), new q05(34867, 4, "ISOSpeed"), new q05(34868, 4, "ISOSpeedLatitudeyyy"), new q05(34869, 4, "ISOSpeedLatitudezzz"), new q05(36864, 2, "ExifVersion"), new q05(36867, 2, "DateTimeOriginal"), new q05(36868, 2, "DateTimeDigitized"), new q05(36880, 2, "OffsetTime"), new q05(36881, 2, "OffsetTimeOriginal"), new q05(36882, 2, "OffsetTimeDigitized"), new q05(37121, 7, "ComponentsConfiguration"), new q05(37122, 5, "CompressedBitsPerPixel"), new q05(37377, 10, "ShutterSpeedValue"), new q05(37378, 5, "ApertureValue"), new q05(37379, 10, "BrightnessValue"), new q05(37380, 10, "ExposureBiasValue"), new q05(37381, 5, "MaxApertureValue"), new q05(37382, 5, "SubjectDistance"), new q05(37383, 3, "MeteringMode"), new q05(37384, 3, "LightSource"), new q05(37385, 3, "Flash"), new q05(37386, 5, "FocalLength"), new q05(37396, 3, "SubjectArea"), new q05(37500, 7, "MakerNote"), new q05(37510, 7, "UserComment"), new q05(37520, 2, "SubSecTime"), new q05(37521, 2, "SubSecTimeOriginal"), new q05(37522, 2, "SubSecTimeDigitized"), new q05(40960, 7, "FlashpixVersion"), new q05(40961, 3, "ColorSpace"), new q05(40962, 3, 4, "PixelXDimension"), new q05(40963, 3, 4, "PixelYDimension"), new q05(40964, 2, "RelatedSoundFile"), new q05(40965, 4, "InteroperabilityIFDPointer"), new q05(41483, 5, "FlashEnergy"), new q05(41484, 7, "SpatialFrequencyResponse"), new q05(41486, 5, "FocalPlaneXResolution"), new q05(41487, 5, "FocalPlaneYResolution"), new q05(41488, 3, "FocalPlaneResolutionUnit"), new q05(41492, 3, "SubjectLocation"), new q05(41493, 5, "ExposureIndex"), new q05(41495, 3, "SensingMethod"), new q05(41728, 7, "FileSource"), new q05(41729, 7, "SceneType"), new q05(41730, 7, "CFAPattern"), new q05(41985, 3, "CustomRendered"), new q05(41986, 3, "ExposureMode"), new q05(41987, 3, "WhiteBalance"), new q05(41988, 5, "DigitalZoomRatio"), new q05(41989, 3, "FocalLengthIn35mmFilm"), new q05(41990, 3, "SceneCaptureType"), new q05(41991, 3, "GainControl"), new q05(41992, 3, "Contrast"), new q05(41993, 3, "Saturation"), new q05(41994, 3, "Sharpness"), new q05(41995, 7, "DeviceSettingDescription"), new q05(41996, 3, "SubjectDistanceRange"), new q05(42016, 2, "ImageUniqueID"), new q05(42032, 2, "CameraOwnerName"), new q05(42033, 2, "BodySerialNumber"), new q05(42034, 5, "LensSpecification"), new q05(42035, 2, "LensMake"), new q05(42036, 2, "LensModel"), new q05(42240, 5, "Gamma"), new q05(50706, 1, "DNGVersion"), new q05(50720, 3, 4, "DefaultCropSize")};
        q05[] q05VarArr3 = {new q05(0, 1, "GPSVersionID"), new q05(1, 2, "GPSLatitudeRef"), new q05(2, 5, 10, "GPSLatitude"), new q05(3, 2, "GPSLongitudeRef"), new q05(4, 5, 10, "GPSLongitude"), new q05(5, 1, "GPSAltitudeRef"), new q05(6, 5, "GPSAltitude"), new q05(7, 5, "GPSTimeStamp"), new q05(8, 2, "GPSSatellites"), new q05(9, 2, "GPSStatus"), new q05(10, 2, "GPSMeasureMode"), new q05(11, 5, "GPSDOP"), new q05(12, 2, "GPSSpeedRef"), new q05(13, 5, "GPSSpeed"), new q05(14, 2, "GPSTrackRef"), new q05(15, 5, "GPSTrack"), new q05(16, 2, "GPSImgDirectionRef"), new q05(17, 5, "GPSImgDirection"), new q05(18, 2, "GPSMapDatum"), new q05(19, 2, "GPSDestLatitudeRef"), new q05(20, 5, "GPSDestLatitude"), new q05(21, 2, "GPSDestLongitudeRef"), new q05(22, 5, "GPSDestLongitude"), new q05(23, 2, "GPSDestBearingRef"), new q05(24, 5, "GPSDestBearing"), new q05(25, 2, "GPSDestDistanceRef"), new q05(26, 5, "GPSDestDistance"), new q05(27, 7, "GPSProcessingMethod"), new q05(28, 7, "GPSAreaInformation"), new q05(29, 2, "GPSDateStamp"), new q05(30, 3, "GPSDifferential"), new q05(31, 5, "GPSHPositioningError")};
        q05[] q05VarArr4 = {new q05(1, 2, "InteroperabilityIndex")};
        q05[] q05VarArr5 = {new q05(254, 4, "NewSubfileType"), new q05(255, 4, "SubfileType"), new q05(256, 3, 4, "ThumbnailImageWidth"), new q05(257, 3, 4, "ThumbnailImageLength"), new q05(258, 3, "BitsPerSample"), new q05(259, 3, "Compression"), new q05(262, 3, "PhotometricInterpretation"), new q05(270, 2, "ImageDescription"), new q05(271, 2, "Make"), new q05(272, 2, "Model"), new q05(273, 3, 4, "StripOffsets"), new q05(274, 3, "ThumbnailOrientation"), new q05(277, 3, "SamplesPerPixel"), new q05(278, 3, 4, "RowsPerStrip"), new q05(279, 3, 4, "StripByteCounts"), new q05(282, 5, "XResolution"), new q05(283, 5, "YResolution"), new q05(284, 3, "PlanarConfiguration"), new q05(296, 3, "ResolutionUnit"), new q05(301, 3, "TransferFunction"), new q05(305, 2, "Software"), new q05(306, 2, "DateTime"), new q05(315, 2, "Artist"), new q05(318, 5, "WhitePoint"), new q05(319, 5, "PrimaryChromaticities"), new q05(330, 4, "SubIFDPointer"), new q05(513, 4, "JPEGInterchangeFormat"), new q05(514, 4, "JPEGInterchangeFormatLength"), new q05(529, 5, "YCbCrCoefficients"), new q05(530, 3, "YCbCrSubSampling"), new q05(531, 3, "YCbCrPositioning"), new q05(532, 5, "ReferenceBlackWhite"), new q05(33432, 2, "Copyright"), new q05(34665, 4, "ExifIFDPointer"), new q05(34853, 4, "GPSInfoIFDPointer"), new q05(50706, 1, "DNGVersion"), new q05(50720, 3, 4, "DefaultCropSize")};
        F = new q05(273, 3, "StripOffsets");
        G = new q05[][]{q05VarArr, q05VarArr2, q05VarArr3, q05VarArr4, q05VarArr5, q05VarArr, new q05[]{new q05(256, 7, "ThumbnailImage"), new q05(8224, 4, "CameraSettingsIFDPointer"), new q05(8256, 4, "ImageProcessingIFDPointer")}, new q05[]{new q05(257, 4, "PreviewImageStart"), new q05(258, 4, "PreviewImageLength")}, new q05[]{new q05(4371, 3, "AspectFrame")}, new q05[]{new q05(55, 3, "ColorSpace")}};
        H = new q05[]{new q05(330, 4, "SubIFDPointer"), new q05(34665, 4, "ExifIFDPointer"), new q05(34853, 4, "GPSInfoIFDPointer"), new q05(40965, 4, "InteroperabilityIFDPointer"), new q05(8224, 1, "CameraSettingsIFDPointer"), new q05(8256, 1, "ImageProcessingIFDPointer")};
        I = new HashMap[10];
        J = new HashMap[10];
        K = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        L = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        M = charsetForName;
        N = "Exif\u0000\u0000".getBytes(charsetForName);
        O = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            q05[][] q05VarArr6 = G;
            if (i >= q05VarArr6.length) {
                HashMap map = L;
                q05[] q05VarArr7 = H;
                map.put(Integer.valueOf(q05VarArr7[0].a), 5);
                map.put(Integer.valueOf(q05VarArr7[1].a), 1);
                map.put(Integer.valueOf(q05VarArr7[2].a), 2);
                map.put(Integer.valueOf(q05VarArr7[3].a), 3);
                map.put(Integer.valueOf(q05VarArr7[4].a), 7);
                map.put(Integer.valueOf(q05VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            I[i] = new HashMap();
            J[i] = new HashMap();
            for (q05 q05Var : q05VarArr6[i]) {
                I[i].put(Integer.valueOf(q05Var.a), q05Var);
                J[i].put(q05Var.b, q05Var);
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.io.InputStream, u05] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v9 */
    public t05(u05 u05Var) {
        q05[][] q05VarArr = G;
        this.d = new HashMap[q05VarArr.length];
        this.e = new HashSet(q05VarArr.length);
        this.f = ByteOrder.BIG_ENDIAN;
        this.c = false;
        boolean z2 = m;
        this.a = null;
        boolean z3 = this.c;
        for (int i = 0; i < q05VarArr.length; i++) {
            try {
                try {
                    this.d[i] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z2) {
                        q();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e) {
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (!z2) {
                    return;
                }
            }
        }
        if (!z3) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(u05Var, 5000);
            this.b = f(bufferedInputStream);
            u05Var = bufferedInputStream;
        }
        int i2 = this.b;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            o05 o05Var = new o05((InputStream) u05Var);
            int i3 = this.b;
            if (i3 == 4) {
                e(o05Var, 0, 0);
            } else if (i3 == 13) {
                h(o05Var);
            } else if (i3 == 9) {
                i(o05Var);
            } else if (i3 == 14) {
                m(o05Var);
            }
        } else {
            s05 s05Var = new s05((InputStream) u05Var);
            if (z3) {
                if (!l(s05Var)) {
                    a();
                    if (!z2) {
                        return;
                    }
                }
                q();
            }
            int i4 = this.b;
            if (i4 == 12 || i4 == 15) {
                d(s05Var, i4);
            } else if (i4 == 7) {
                g(s05Var);
            } else if (i4 == 10) {
                k(s05Var);
            } else {
                j(s05Var);
            }
            s05Var.g(this.h);
            v(s05Var);
        }
        a();
        if (!z2) {
            return;
        }
        q();
    }

    public static ByteOrder r(o05 o05Var) throws IOException {
        short s2 = o05Var.readShort();
        boolean z2 = m;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 != 19789) {
            w46.l("Invalid byte order: ", Integer.toHexString(s2));
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.d;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(M);
            map.put("DateTime", new p05(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", p05.a(0L, this.f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", p05.a(0L, this.f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", p05.a(0L, this.f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", p05.a(0L, this.f));
        }
    }

    public final String b(String str) {
        p05 p05VarC = c(str);
        if (p05VarC != null) {
            int i = p05VarC.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                r05[] r05VarArr = (r05[]) p05VarC.g(this.f);
                if (r05VarArr == null || r05VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(r05VarArr));
                    return null;
                }
                r05 r05Var = r05VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (r05Var.a / r05Var.b));
                r05 r05Var2 = r05VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (r05Var2.a / r05Var2.b));
                r05 r05Var3 = r05VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (r05Var3.a / r05Var3.b)));
            }
            if (!K.contains(str)) {
                return p05VarC.f(this.f);
            }
            try {
                return Double.toString(p05VarC.d(this.f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final p05 c(String str) {
        p05 p05Var;
        int i;
        p05 p05Var2;
        if ("ISOSpeedRatings".equals(str)) {
            if (m) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.b) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (p05Var2 = this.l) != null)) {
            return p05Var2;
        }
        for (int i2 = 0; i2 < G.length; i2++) {
            p05 p05Var3 = (p05) this.d[i2].get(str);
            if (p05Var3 != null) {
                return p05Var3;
            }
        }
        if (!"Xmp".equals(str) || (p05Var = this.l) == null) {
            return null;
        }
        return p05Var;
    }

    public final void d(s05 s05Var, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i == 15 && i3 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                zr4.P(mediaMetadataRetriever, new n05(s05Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", p05.c(Integer.parseInt(strExtractMetadata), this.f));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", p05.c(Integer.parseInt(strExtractMetadata3), this.f));
                }
                if (strExtractMetadata2 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata2);
                    if (i4 == 90) {
                        i2 = 6;
                    } else if (i4 != 180) {
                        i2 = i4 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", p05.c(i2, this.f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata4);
                    int i6 = Integer.parseInt(strExtractMetadata5);
                    if (i6 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    s05Var.g(i5);
                    byte[] bArr = new byte[6];
                    s05Var.readFully(bArr);
                    int i7 = i5 + 6;
                    int i8 = i6 - 6;
                    if (!Arrays.equals(bArr, N)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    s05Var.readFully(bArr2);
                    this.h = i7;
                    s(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata8);
                    int i10 = Integer.parseInt(strExtractMetadata9);
                    long j = i9;
                    s05Var.g(j);
                    byte[] bArr3 = new byte[i10];
                    s05Var.readFully(bArr3);
                    this.l = new p05(j, bArr3, 1, i10);
                }
                if (m) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d A[LOOP:0: B:10:0x0034->B:55:0x015d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00a0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00a3. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00a6. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(defpackage.o05 r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t05.e(o05, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        o05 o05Var;
        int i2;
        o05 o05Var2;
        int i3;
        int i4;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = p;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr[i6] != bytes[i6]) {
                        o05 o05Var3 = null;
                        try {
                            o05Var = new o05(bArr);
                            try {
                                try {
                                    long j2 = o05Var.readInt();
                                    byte[] bArr3 = new byte[4];
                                    o05Var.readFully(bArr3);
                                    if (Arrays.equals(bArr3, q)) {
                                        if (j2 == 1) {
                                            j2 = o05Var.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                                o05Var.close();
                                                i = 0;
                                                i2 = 0;
                                            }
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            o05Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        o05Var.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, r)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, s)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, t) || Arrays.equals(bArr4, u)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    o05Var.close();
                                                                    i2 = 12;
                                                                } else if (z4) {
                                                                    o05Var.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (m) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (o05Var != null) {
                                                                    o05Var.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        o05Var.close();
                                                        i2 = i;
                                                    }
                                                }
                                                i = 0;
                                                o05Var.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        o05Var.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                o05Var3 = o05Var;
                                if (o05Var3 != null) {
                                    o05Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            o05Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (o05Var3 != null) {
                                o05Var3.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            o05Var2 = new o05(bArr);
                            try {
                                ByteOrder byteOrderR = r(o05Var2);
                                this.f = byteOrderR;
                                o05Var2.u = byteOrderR;
                                short s2 = o05Var2.readShort();
                                i3 = (s2 == 20306 || s2 == 21330) ? 1 : i;
                                o05Var2.close();
                            } catch (Exception unused2) {
                                if (o05Var2 != null) {
                                    o05Var2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                o05Var3 = o05Var2;
                                if (o05Var3 != null) {
                                    o05Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            o05Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            o05 o05Var4 = new o05(bArr);
                            try {
                                ByteOrder byteOrderR2 = r(o05Var4);
                                this.f = byteOrderR2;
                                o05Var4.u = byteOrderR2;
                                i4 = o05Var4.readShort() != 85 ? i : 1;
                                o05Var4.close();
                            } catch (Exception unused4) {
                                o05Var3 = o05Var4;
                                if (o05Var3 != null) {
                                    o05Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                o05Var3 = o05Var4;
                                if (o05Var3 != null) {
                                    o05Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = x;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = z;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = A;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void g(s05 s05Var) throws Throwable {
        int i;
        int i2;
        j(s05Var);
        HashMap[] mapArr = this.d;
        p05 p05Var = (p05) mapArr[1].get("MakerNote");
        if (p05Var != null) {
            s05 s05Var2 = new s05(p05Var.d);
            s05Var2.u = this.f;
            byte[] bArr = v;
            byte[] bArr2 = new byte[bArr.length];
            s05Var2.readFully(bArr2);
            s05Var2.g(0L);
            byte[] bArr3 = w;
            byte[] bArr4 = new byte[bArr3.length];
            s05Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                s05Var2.g(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                s05Var2.g(12L);
            }
            t(s05Var2, 6);
            p05 p05Var2 = (p05) mapArr[7].get("PreviewImageStart");
            p05 p05Var3 = (p05) mapArr[7].get("PreviewImageLength");
            if (p05Var2 != null && p05Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", p05Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", p05Var3);
            }
            p05 p05Var4 = (p05) mapArr[8].get("AspectFrame");
            if (p05Var4 != null) {
                int[] iArr = (int[]) p05Var4.g(this.f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                p05 p05VarC = p05.c(i5, this.f);
                p05 p05VarC2 = p05.c(i6, this.f);
                mapArr[0].put("ImageWidth", p05VarC);
                mapArr[0].put("ImageLength", p05VarC2);
            }
        }
    }

    public final void h(o05 o05Var) throws Throwable {
        if (m) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + o05Var);
        }
        o05Var.u = ByteOrder.BIG_ENDIAN;
        int i = o05Var.t;
        o05Var.c(x.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                return;
            }
            try {
                int i2 = o05Var.readInt();
                int i3 = o05Var.readInt();
                int i4 = o05Var.t;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z2) {
                    this.h = i6;
                    byte[] bArr = new byte[i2];
                    o05Var.readFully(bArr);
                    int i7 = o05Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    s(0, bArr);
                    y();
                    v(new o05(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = y;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        o05Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = o05Var.t - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            o05Var.readFully(bArr4);
                            this.l = new p05(i8, bArr4, 1, i9);
                            z3 = true;
                        }
                    }
                }
                o05Var.c(i5 - o05Var.t);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void i(o05 o05Var) throws Throwable {
        boolean z2 = m;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + o05Var);
        }
        o05Var.c(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        o05Var.readFully(bArr);
        o05Var.readFully(bArr2);
        o05Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        o05Var.c(i - o05Var.t);
        o05Var.readFully(bArr4);
        e(new o05(bArr4), i, 5);
        o05Var.c(i3 - o05Var.t);
        o05Var.u = ByteOrder.BIG_ENDIAN;
        int i4 = o05Var.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = o05Var.readUnsignedShort();
            int unsignedShort2 = o05Var.readUnsignedShort();
            if (unsignedShort == F.a) {
                short s2 = o05Var.readShort();
                short s3 = o05Var.readShort();
                p05 p05VarC = p05.c(s2, this.f);
                p05 p05VarC2 = p05.c(s3, this.f);
                HashMap[] mapArr = this.d;
                mapArr[0].put("ImageLength", p05VarC);
                mapArr[0].put("ImageWidth", p05VarC2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s2) + ", width: " + ((int) s3));
                    return;
                }
                return;
            }
            o05Var.c(unsignedShort2);
        }
    }

    public final void j(s05 s05Var) throws Throwable {
        p(s05Var);
        t(s05Var, 0);
        x(s05Var, 0);
        x(s05Var, 5);
        x(s05Var, 4);
        y();
        if (this.b == 8) {
            HashMap[] mapArr = this.d;
            p05 p05Var = (p05) mapArr[1].get("MakerNote");
            if (p05Var != null) {
                s05 s05Var2 = new s05(p05Var.d);
                s05Var2.u = this.f;
                s05Var2.c(6);
                t(s05Var2, 9);
                p05 p05Var2 = (p05) mapArr[9].get("ColorSpace");
                if (p05Var2 != null) {
                    mapArr[1].put("ColorSpace", p05Var2);
                }
            }
        }
    }

    public final void k(s05 s05Var) throws Throwable {
        if (m) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + s05Var);
        }
        j(s05Var);
        HashMap[] mapArr = this.d;
        p05 p05Var = (p05) mapArr[0].get("JpgFromRaw");
        if (p05Var != null) {
            e(new o05(p05Var.d), (int) p05Var.c, 5);
        }
        p05 p05Var2 = (p05) mapArr[0].get("ISO");
        p05 p05Var3 = (p05) mapArr[1].get("PhotographicSensitivity");
        if (p05Var2 == null || p05Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", p05Var2);
    }

    public final boolean l(s05 s05Var) throws IOException {
        byte[] bArr = N;
        byte[] bArr2 = new byte[bArr.length];
        s05Var.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length << 1);
            }
            int i2 = s05Var.q.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.h = bArr.length;
                s(0, bArrCopyOf2);
                return true;
            }
            i += i2;
            s05Var.t += i2;
        }
    }

    public final void m(o05 o05Var) throws Throwable {
        if (m) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + o05Var);
        }
        o05Var.u = ByteOrder.LITTLE_ENDIAN;
        o05Var.c(z.length);
        int i = o05Var.readInt() + 8;
        byte[] bArr = A;
        o05Var.c(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                o05Var.readFully(bArr2);
                int i2 = o05Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(B, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    o05Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = N;
                    if (as4.Z(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.h = i3;
                    s(0, bArrCopyOfRange);
                    v(new o05(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                o05Var.c(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void n(o05 o05Var, HashMap map) throws Throwable {
        p05 p05Var = (p05) map.get("JPEGInterchangeFormat");
        p05 p05Var2 = (p05) map.get("JPEGInterchangeFormatLength");
        if (p05Var == null || p05Var2 == null) {
            return;
        }
        int iE = p05Var.e(this.f);
        int iE2 = p05Var2.e(this.f);
        if (this.b == 7) {
            iE += this.i;
        }
        if (iE > 0 && iE2 > 0 && this.a == null) {
            o05Var.c(iE);
            o05Var.readFully(new byte[iE2]);
        }
        if (m) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iE + ", length: " + iE2);
        }
    }

    public final boolean o(HashMap map) {
        p05 p05Var = (p05) map.get("ImageLength");
        p05 p05Var2 = (p05) map.get("ImageWidth");
        if (p05Var == null || p05Var2 == null) {
            return false;
        }
        return p05Var.e(this.f) <= 512 && p05Var2.e(this.f) <= 512;
    }

    public final void p(s05 s05Var) throws IOException {
        ByteOrder byteOrderR = r(s05Var);
        this.f = byteOrderR;
        s05Var.u = byteOrderR;
        int unsignedShort = s05Var.readUnsignedShort();
        int i = this.b;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            w46.l("Invalid start code: ", Integer.toHexString(unsignedShort));
            return;
        }
        int i2 = s05Var.readInt();
        if (i2 < 8) {
            w46.k(bjb.C(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            s05Var.c(i3);
        }
    }

    public final void q() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.d;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbT = lra.t(i, "The size of tag group[", "]: ");
            sbT.append(mapArr[i].size());
            Log.d("ExifInterface", sbT.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                p05 p05Var = (p05) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + p05Var.toString() + ", tagValue: '" + p05Var.f(this.f) + "'");
            }
            i++;
        }
    }

    public final void s(int i, byte[] bArr) throws IOException {
        s05 s05Var = new s05(bArr);
        p(s05Var);
        t(s05Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:103:0x0218  */
    /* JADX WARN: Code duplicated, block: B:104:0x0224  */
    /* JADX WARN: Code duplicated, block: B:106:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0285  */
    /* JADX WARN: Code duplicated, block: B:120:0x0289  */
    /* JADX WARN: Code duplicated, block: B:122:0x0291  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x02db  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:141:0x0318  */
    /* JADX WARN: Code duplicated, block: B:168:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:66:0x014c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x017f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0183  */
    /* JADX WARN: Code duplicated, block: B:80:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0202  */
    /* JADX WARN: Code duplicated, block: B:97:0x0206  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x0291, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0158, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01dd, please report this as an issue */
    public final void t(s05 s05Var, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strM;
        int i3;
        int i4 = s05Var.t;
        int i5 = s05Var.w;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.e;
        hashSet2.add(numValueOf);
        short s2 = s05Var.readShort();
        boolean z3 = m;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (s2 > 0) {
            short s3 = 0;
            while (true) {
                mapArr = this.d;
                if (s3 >= s2) {
                    break;
                }
                int unsignedShort2 = s05Var.readUnsignedShort();
                int unsignedShort3 = s05Var.readUnsignedShort();
                int i6 = s05Var.readInt();
                long j6 = ((long) s05Var.t) + 4;
                short s4 = s2;
                q05 q05Var = (q05) I[i].get(Integer.valueOf(unsignedShort2));
                if (z3) {
                    Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), q05Var != null ? q05Var.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
                }
                if (q05Var != null) {
                    if (unsignedShort3 > 0) {
                        int[] iArr = D;
                        if (unsignedShort3 < iArr.length) {
                            byte b = q05Var.c;
                            if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i2 = q05Var.d) == unsignedShort3 || (((b == 4 || i2 == 4) && unsignedShort3 == 3) || (((b == 9 || i2 == 9) && unsignedShort3 == 8) || ((b == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                                if (unsignedShort3 == 7) {
                                    unsignedShort3 = b;
                                }
                                j = j6;
                                j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                                if (j2 < 0 || j2 > 2147483647L) {
                                    if (z3 != 0) {
                                        Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                    }
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                            } else if (z3 != 0) {
                                Log.d("ExifInterface", "Skip the tag entry since data format (" + C[unsignedShort3] + ") is unexpected for tag: " + q05Var.b);
                            }
                        }
                        j3 = j;
                        if (z2) {
                            if (j2 > 4) {
                                i3 = s05Var.readInt();
                                if (z3 != 0) {
                                    Log.d("ExifInterface", "seek to data offset: " + i3);
                                }
                                if (this.b == 7) {
                                    if ("MakerNote".equals(q05Var.b)) {
                                        this.i = i3;
                                    } else if (i != 6 && "ThumbnailImage".equals(q05Var.b)) {
                                        this.j = i3;
                                        this.k = i6;
                                        p05 p05VarC = p05.c(6, this.f);
                                        p05 p05VarA = p05.a(this.j, this.f);
                                        p05 p05VarA2 = p05.a(this.k, this.f);
                                        mapArr[4].put("Compression", p05VarC);
                                        mapArr[4].put("JPEGInterchangeFormat", p05VarA);
                                        mapArr[4].put("JPEGInterchangeFormatLength", p05VarA2);
                                    }
                                }
                                s05Var.g(i3);
                            } else {
                                j3 = j3;
                                unsignedShort2 = unsignedShort2;
                                q05Var = q05Var;
                            }
                            num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                            if (z3 != 0) {
                                Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                            }
                            if (num != null) {
                                if (unsignedShort3 != 3) {
                                    if (unsignedShort3 == 4) {
                                        j5 = ((long) s05Var.readInt()) & 4294967295L;
                                    } else if (unsignedShort3 == 8) {
                                        unsignedShort = s05Var.readShort();
                                    } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                        unsignedShort = s05Var.readInt();
                                    } else {
                                        j5 = -1;
                                    }
                                    if (z3 != 0) {
                                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), q05Var.b));
                                    }
                                    if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                        hashSet = hashSet2;
                                        if (z3 != 0) {
                                            strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                            if (i5 != -1) {
                                                strM = strM + " (total length: " + i5 + ")";
                                            }
                                            Log.d("ExifInterface", strM);
                                        }
                                    } else {
                                        hashSet = hashSet2;
                                        if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                            s05Var.g(j5);
                                            t(s05Var, num.intValue());
                                        } else if (z3 != 0) {
                                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                        }
                                    }
                                    s05Var.g(j3);
                                } else {
                                    unsignedShort = s05Var.readUnsignedShort();
                                }
                                j5 = unsignedShort;
                                if (z3 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), q05Var.b));
                                }
                                if (j5 > 0) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                        if (i5 != -1) {
                                            strM = strM + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                        if (i5 != -1) {
                                            strM = strM + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM);
                                    }
                                }
                                s05Var.g(j3);
                            } else {
                                hashSet = hashSet2;
                                j4 = j3;
                                int i7 = s05Var.t + this.h;
                                byte[] bArr = new byte[(int) j2];
                                s05Var.readFully(bArr);
                                p05 p05Var = new p05(i7, bArr, unsignedShort3, i6);
                                HashMap map = mapArr[i];
                                str = q05Var.b;
                                map.put(str, p05Var);
                                if ("DNGVersion".equals(str)) {
                                    this.b = 3;
                                }
                                if (((!"Make".equals(str) || "Model".equals(str)) && p05Var.f(this.f).contains("PENTAX")) || ("Compression".equals(str) && p05Var.e(this.f) == 65535)) {
                                    this.b = 8;
                                }
                                if (s05Var.t != j4) {
                                    s05Var.g(j4);
                                }
                            }
                        } else {
                            s05Var.g(j3);
                            hashSet = hashSet2;
                        }
                        s3 = (short) (s3 + 1);
                        hashSet2 = hashSet;
                        s2 = s4;
                        z3 = z3;
                    }
                    j = j6;
                    if (z3 != 0) {
                        Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                    }
                    j2 = 0;
                    z2 = false;
                    j3 = j;
                    if (z2) {
                        s05Var.g(j3);
                        hashSet = hashSet2;
                    } else {
                        if (j2 > 4) {
                            i3 = s05Var.readInt();
                            if (z3 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.b == 7) {
                                if ("MakerNote".equals(q05Var.b)) {
                                    this.i = i3;
                                } else if (i != 6) {
                                }
                            }
                            s05Var.g(i3);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            q05Var = q05Var;
                        }
                        num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) s05Var.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    if (unsignedShort3 != 9) {
                                    }
                                    unsignedShort = s05Var.readInt();
                                } else {
                                    unsignedShort = s05Var.readShort();
                                }
                                if (z3 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), q05Var.b));
                                }
                                if (j5 > 0) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                        if (i5 != -1) {
                                            strM = strM + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                        if (i5 != -1) {
                                            strM = strM + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strM);
                                    }
                                }
                                s05Var.g(j3);
                            } else {
                                unsignedShort = s05Var.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), q05Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strM = strM + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strM = strM + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM);
                                }
                            }
                            s05Var.g(j3);
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i8 = s05Var.t + this.h;
                            byte[] bArr2 = new byte[(int) j2];
                            s05Var.readFully(bArr2);
                            p05 p05Var2 = new p05(i8, bArr2, unsignedShort3, i6);
                            HashMap map2 = mapArr[i];
                            str = q05Var.b;
                            map2.put(str, p05Var2);
                            if ("DNGVersion".equals(str)) {
                                this.b = 3;
                            }
                            if (!"Make".equals(str)) {
                            }
                            this.b = 8;
                            if (s05Var.t != j4) {
                                s05Var.g(j4);
                            }
                        }
                    }
                    s3 = (short) (s3 + 1);
                    hashSet2 = hashSet;
                    s2 = s4;
                    z3 = z3;
                } else if (z3) {
                    Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
                }
                j = j6;
                j2 = 0;
                z2 = false;
                j3 = j;
                if (z2) {
                    s05Var.g(j3);
                    hashSet = hashSet2;
                } else {
                    if (j2 > 4) {
                        i3 = s05Var.readInt();
                        if (z3 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.b == 7) {
                            if ("MakerNote".equals(q05Var.b)) {
                                this.i = i3;
                            } else if (i != 6) {
                            }
                        }
                        s05Var.g(i3);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        q05Var = q05Var;
                    }
                    num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) s05Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = s05Var.readInt();
                            } else {
                                unsignedShort = s05Var.readShort();
                            }
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), q05Var.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strM = strM + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                    if (i5 != -1) {
                                        strM = strM + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strM);
                                }
                            }
                            s05Var.g(j3);
                        } else {
                            unsignedShort = s05Var.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), q05Var.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                if (i5 != -1) {
                                    strM = strM + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strM = tb2.m("Skip jump into the IFD since its offset is invalid: ", j5);
                                if (i5 != -1) {
                                    strM = strM + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strM);
                            }
                        }
                        s05Var.g(j3);
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i9 = s05Var.t + this.h;
                        byte[] bArr3 = new byte[(int) j2];
                        s05Var.readFully(bArr3);
                        p05 p05Var3 = new p05(i9, bArr3, unsignedShort3, i6);
                        HashMap map3 = mapArr[i];
                        str = q05Var.b;
                        map3.put(str, p05Var3);
                        if ("DNGVersion".equals(str)) {
                            this.b = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.b = 8;
                        if (s05Var.t != j4) {
                            s05Var.g(j4);
                        }
                    }
                }
                s3 = (short) (s3 + 1);
                hashSet2 = hashSet;
                s2 = s4;
                z3 = z3;
            }
            HashSet hashSet3 = hashSet2;
            boolean z4 = z3;
            int i10 = s05Var.readInt();
            if (z4) {
                Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i10)));
            }
            long j7 = i10;
            if (j7 <= 0) {
                if (z4) {
                    Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i10);
                    return;
                }
                return;
            }
            if (hashSet3.contains(Integer.valueOf(i10))) {
                if (z4) {
                    Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i10);
                    return;
                }
                return;
            }
            s05Var.g(j7);
            if (mapArr[4].isEmpty()) {
                t(s05Var, 4);
            } else if (mapArr[5].isEmpty()) {
                t(s05Var, 5);
            }
        }
    }

    public final void u(int i, String str, String str2) {
        HashMap[] mapArr = this.d;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (p05) map.get(str));
        mapArr[i].remove(str);
    }

    public final void v(o05 o05Var) throws Throwable {
        p05 p05Var;
        int iE;
        HashMap map = this.d[4];
        p05 p05Var2 = (p05) map.get("Compression");
        if (p05Var2 == null) {
            n(o05Var, map);
            return;
        }
        int iE2 = p05Var2.e(this.f);
        if (iE2 != 1) {
            if (iE2 == 6) {
                n(o05Var, map);
                return;
            } else if (iE2 != 7) {
                return;
            }
        }
        p05 p05Var3 = (p05) map.get("BitsPerSample");
        if (p05Var3 != null) {
            int[] iArr = (int[]) p05Var3.g(this.f);
            int[] iArr2 = n;
            if (Arrays.equals(iArr2, iArr) || (this.b == 3 && (p05Var = (p05) map.get("PhotometricInterpretation")) != null && (((iE = p05Var.e(this.f)) == 1 && Arrays.equals(iArr, o)) || (iE == 6 && Arrays.equals(iArr, iArr2))))) {
                p05 p05Var4 = (p05) map.get("StripOffsets");
                p05 p05Var5 = (p05) map.get("StripByteCounts");
                if (p05Var4 == null || p05Var5 == null) {
                    return;
                }
                long[] jArrG = as4.G(p05Var4.g(this.f));
                long[] jArrG2 = as4.G(p05Var5.g(this.f));
                if (jArrG == null || jArrG.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrG2 == null || jArrG2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrG.length != jArrG2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrG2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.g = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrG.length; i3++) {
                    int i4 = (int) jArrG[i3];
                    int i5 = (int) jArrG2[i3];
                    if (i3 < jArrG.length - 1 && i4 + i5 != jArrG[i3 + 1]) {
                        this.g = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        o05Var.c(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            o05Var.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.g) {
                    long j3 = jArrG[0];
                    return;
                }
                return;
            }
        }
        if (m) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void w(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.d;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = m;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        p05 p05Var = (p05) mapArr[i].get("ImageLength");
        p05 p05Var2 = (p05) mapArr[i].get("ImageWidth");
        p05 p05Var3 = (p05) mapArr[i2].get("ImageLength");
        p05 p05Var4 = (p05) mapArr[i2].get("ImageWidth");
        if (p05Var == null || p05Var2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (p05Var3 == null || p05Var4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iE = p05Var.e(this.f);
        int iE2 = p05Var2.e(this.f);
        int iE3 = p05Var3.e(this.f);
        int iE4 = p05Var4.e(this.f);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void x(s05 s05Var, int i) throws Throwable {
        p05 p05VarC;
        p05 p05VarC2;
        HashMap[] mapArr = this.d;
        p05 p05Var = (p05) mapArr[i].get("DefaultCropSize");
        p05 p05Var2 = (p05) mapArr[i].get("SensorTopBorder");
        p05 p05Var3 = (p05) mapArr[i].get("SensorLeftBorder");
        p05 p05Var4 = (p05) mapArr[i].get("SensorBottomBorder");
        p05 p05Var5 = (p05) mapArr[i].get("SensorRightBorder");
        if (p05Var != null) {
            int i2 = p05Var.a;
            ByteOrder byteOrder = this.f;
            if (i2 == 5) {
                r05[] r05VarArr = (r05[]) p05Var.g(byteOrder);
                if (r05VarArr == null || r05VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(r05VarArr));
                    return;
                }
                p05VarC = p05.b(r05VarArr[0], this.f);
                p05VarC2 = p05.b(r05VarArr[1], this.f);
            } else {
                int[] iArr = (int[]) p05Var.g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                p05VarC = p05.c(iArr[0], this.f);
                p05VarC2 = p05.c(iArr[1], this.f);
            }
            mapArr[i].put("ImageWidth", p05VarC);
            mapArr[i].put("ImageLength", p05VarC2);
            return;
        }
        if (p05Var2 != null && p05Var3 != null && p05Var4 != null && p05Var5 != null) {
            int iE = p05Var2.e(this.f);
            int iE2 = p05Var4.e(this.f);
            int iE3 = p05Var5.e(this.f);
            int iE4 = p05Var3.e(this.f);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            p05 p05VarC3 = p05.c(iE2 - iE, this.f);
            p05 p05VarC4 = p05.c(iE3 - iE4, this.f);
            mapArr[i].put("ImageLength", p05VarC3);
            mapArr[i].put("ImageWidth", p05VarC4);
            return;
        }
        p05 p05Var6 = (p05) mapArr[i].get("ImageLength");
        p05 p05Var7 = (p05) mapArr[i].get("ImageWidth");
        if (p05Var6 == null || p05Var7 == null) {
            p05 p05Var8 = (p05) mapArr[i].get("JPEGInterchangeFormat");
            p05 p05Var9 = (p05) mapArr[i].get("JPEGInterchangeFormatLength");
            if (p05Var8 == null || p05Var9 == null) {
                return;
            }
            int iE5 = p05Var8.e(this.f);
            int iE6 = p05Var8.e(this.f);
            s05Var.g(iE5);
            byte[] bArr = new byte[iE6];
            s05Var.readFully(bArr);
            e(new o05(bArr), iE5, i);
        }
    }

    public final void y() throws Throwable {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap[] mapArr = this.d;
        p05 p05Var = (p05) mapArr[1].get("PixelXDimension");
        p05 p05Var2 = (p05) mapArr[1].get("PixelYDimension");
        if (p05Var != null && p05Var2 != null) {
            mapArr[0].put("ImageWidth", p05Var);
            mapArr[0].put("ImageLength", p05Var2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!o(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        u(0, "ThumbnailOrientation", "Orientation");
        u(0, "ThumbnailImageLength", "ImageLength");
        u(0, "ThumbnailImageWidth", "ImageWidth");
        u(5, "ThumbnailOrientation", "Orientation");
        u(5, "ThumbnailImageLength", "ImageLength");
        u(5, "ThumbnailImageWidth", "ImageWidth");
        u(4, "Orientation", "ThumbnailOrientation");
        u(4, "ImageLength", "ThumbnailImageLength");
        u(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
