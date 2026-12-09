package defpackage;

import android.net.ssl.EchConfigMismatchException;
import android.os.ProfilingManager;
import android.os.VibratorManager;
import android.util.Base64;
import android.util.CloseGuard;
import android.util.JsonReader;
import android.view.autofill.AutofillValue;
import android.view.contentcapture.ContentCaptureSession;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z4 implements fe0, hy1, xf3, ml4 {
    public final /* synthetic */ byte q;

    public /* synthetic */ z4(byte b) {
        this.q = b;
    }

    public static /* bridge */ /* synthetic */ EchConfigMismatchException e(Object obj) {
        return (EchConfigMismatchException) obj;
    }

    public static /* bridge */ /* synthetic */ ProfilingManager f(Object obj) {
        return (ProfilingManager) obj;
    }

    public static /* bridge */ /* synthetic */ VibratorManager g(Object obj) {
        return (VibratorManager) obj;
    }

    public static /* bridge */ /* synthetic */ CloseGuard h(Object obj) {
        return (CloseGuard) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillValue i(Object obj) {
        return (AutofillValue) obj;
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession j(Object obj) {
        return (ContentCaptureSession) obj;
    }

    public static /* synthetic */ void k(int i) {
        throw new IllegalArgumentException("Length too large: " + i + i);
    }

    public static /* synthetic */ void l(int i, int i2, Object obj, String str) {
        throw new IllegalArgumentException((str + i + obj + i2 + ')').toString());
    }

    public static /* bridge */ /* synthetic */ boolean n(Object obj) {
        return obj instanceof EchConfigMismatchException;
    }

    public static /* bridge */ /* synthetic */ Class o() {
        return VibratorManager.class;
    }

    public static /* bridge */ /* synthetic */ Class p() {
        return ProfilingManager.class;
    }

    @Override // defpackage.xf3
    public final Object a(JsonReader jsonReader) throws IOException {
        boolean z = false;
        switch (this.q) {
            case 24:
                w1 w1Var = new w1(z);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "libraryName":
                            w1Var.q0(jsonReader.nextString());
                            break;
                        case "arch":
                            w1Var.o0(jsonReader.nextString());
                            break;
                        case "buildId":
                            w1Var.p0(jsonReader.nextString());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return w1Var.G();
            case 25:
                jsonReader.beginObject();
                String strNextString = null;
                byte[] bArrDecode = null;
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    if (strNextName2.equals("filename")) {
                        strNextString = jsonReader.nextString();
                        if (strNextString == null) {
                            vbd.s("Null filename");
                            return null;
                        }
                    } else if (strNextName2.equals("contents")) {
                        bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                        if (bArrDecode == null) {
                            vbd.s("Null contents");
                            return null;
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (strNextString != null && bArrDecode != null) {
                    return new xo0(strNextString, bArrDecode);
                }
                StringBuilder sb = new StringBuilder();
                if (strNextString == null) {
                    sb.append(" filename");
                }
                if (bArrDecode == null) {
                    sb.append(" contents");
                }
                ds.r(tb2.o("Missing required properties:", sb));
                return null;
            default:
                xp0 xp0Var = new xp0();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName3 = jsonReader.nextName();
                    strNextName3.getClass();
                    switch (strNextName3) {
                        case "parameterKey":
                            xp0Var.b(jsonReader.nextString());
                            break;
                        case "templateVersion":
                            xp0Var.d(jsonReader.nextLong());
                            break;
                        case "rolloutVariant":
                            jsonReader.beginObject();
                            String strNextString2 = null;
                            String strNextString3 = null;
                            while (jsonReader.hasNext()) {
                                String strNextName4 = jsonReader.nextName();
                                strNextName4.getClass();
                                if (strNextName4.equals("variantId")) {
                                    strNextString3 = jsonReader.nextString();
                                    if (strNextString3 == null) {
                                        vbd.s("Null variantId");
                                        return null;
                                    }
                                } else if (strNextName4.equals("rolloutId")) {
                                    strNextString2 = jsonReader.nextString();
                                    if (strNextString2 == null) {
                                        vbd.s("Null rolloutId");
                                        return null;
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            if (strNextString2 != null && strNextString3 != null) {
                                xp0Var.a = new zp0(strNextString2, strNextString3);
                                break;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                if (strNextString2 == null) {
                                    sb2.append(" rolloutId");
                                }
                                if (strNextString3 == null) {
                                    sb2.append(" variantId");
                                }
                                ds.r(tb2.o("Missing required properties:", sb2));
                                return null;
                            }
                            break;
                        case "parameterValue":
                            xp0Var.c(jsonReader.nextString());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return xp0Var.a();
        }
    }

    @Override // defpackage.ml4
    public final float b(float f) {
        if (f < 0.36363637f) {
            return 7.5625f * f * f;
        }
        if (f < 0.72727275f) {
            float f2 = f - 0.54545456f;
            return b3.b(f2, 7.5625f, f2, 0.75f);
        }
        if (f < 0.90909094f) {
            float f3 = f - 0.8181818f;
            return b3.b(f3, 7.5625f, f3, 0.9375f);
        }
        float f4 = f - 0.95454544f;
        return b3.b(f4, 7.5625f, f4, 0.984375f);
    }

    @Override // defpackage.fe0
    public final int d(int i, eh7 eh7Var) {
        return lra.d(1.0f, 0.0f, (i + 0) / 2.0f);
    }

    @Override // defpackage.hy1
    public final void cancel() {
    }
}
