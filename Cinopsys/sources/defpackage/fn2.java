package defpackage;

import android.graphics.ColorSpace;
import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fn2 implements pe4, xf3 {
    public final /* synthetic */ byte q;

    public /* synthetic */ fn2(byte b) {
        this.q = b;
    }

    public static /* bridge */ /* synthetic */ ColorSpace d(Object obj) {
        return (ColorSpace) obj;
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void f(String str, Object obj) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    @Override // defpackage.xf3
    public final Object a(JsonReader jsonReader) throws IOException {
        switch (this.q) {
            case 26:
                jsonReader.beginObject();
                byte b = 0;
                int iNextInt = 0;
                String strNextString = null;
                List listB = null;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "frames":
                            listB = yf3.b(jsonReader, new fn2((byte) 28));
                            if (listB != null) {
                                break;
                            } else {
                                vbd.s("Null frames");
                                return null;
                            }
                            break;
                        case "name":
                            strNextString = jsonReader.nextString();
                            if (strNextString != null) {
                                break;
                            } else {
                                vbd.s("Null name");
                                return null;
                            }
                            break;
                        case "importance":
                            iNextInt = jsonReader.nextInt();
                            b = (byte) (b | 1);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                if (b == 1 && strNextString != null && listB != null) {
                    return new pp0(iNextInt, strNextString, listB);
                }
                StringBuilder sb = new StringBuilder();
                if (strNextString == null) {
                    sb.append(" name");
                }
                if ((b & 1) == 0) {
                    sb.append(" importance");
                }
                if (listB == null) {
                    sb.append(" frames");
                }
                ds.r(tb2.o("Missing required properties:", sb));
                return null;
            case 27:
                jsonReader.beginObject();
                byte b2 = 0;
                String strNextString2 = null;
                String str = null;
                long jNextLong = 0;
                long jNextLong2 = 0;
                while (true) {
                    if (!jsonReader.hasNext()) {
                        jsonReader.endObject();
                        if (b2 == 3 && strNextString2 != null) {
                            return new mp0(jNextLong, jNextLong2, strNextString2, str);
                        }
                        StringBuilder sb2 = new StringBuilder();
                        if ((b2 & 1) == 0) {
                            sb2.append(" baseAddress");
                        }
                        if ((b2 & 2) == 0) {
                            sb2.append(" size");
                        }
                        if (strNextString2 == null) {
                            sb2.append(" name");
                        }
                        ds.r(tb2.o("Missing required properties:", sb2));
                        return null;
                    }
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    switch (strNextName2) {
                        case "name":
                            strNextString2 = jsonReader.nextString();
                            if (strNextString2 != null) {
                                break;
                            } else {
                                vbd.s("Null name");
                                return null;
                            }
                            break;
                        case "size":
                            b2 = (byte) (b2 | 2);
                            jNextLong2 = jsonReader.nextLong();
                            break;
                        case "uuid":
                            str = new String(Base64.decode(jsonReader.nextString(), 2), vf3.a);
                            break;
                        case "baseAddress":
                            b2 = (byte) (b2 | 1);
                            jNextLong = jsonReader.nextLong();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                break;
            default:
                return yf3.f(jsonReader);
        }
    }

    @Override // defpackage.pe4
    public final double c(double d) {
        switch (this.q) {
            case 17:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 18:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 19:
                float[] fArr = in2.a;
                return in2.b(in2.c, d);
            case 20:
                float[] fArr2 = in2.a;
                return in2.a(in2.c, d);
            case 21:
                float[] fArr3 = in2.a;
                return in2.d(in2.d, d);
            default:
                float[] fArr4 = in2.a;
                return in2.c(in2.d, d);
        }
    }
}
