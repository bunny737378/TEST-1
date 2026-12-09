package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class kh0 implements ma5 {
    public final /* synthetic */ byte a;
    public final ksi b;
    public final yra c;

    public /* synthetic */ kh0(ksi ksiVar, yra yraVar, byte b) {
        this.a = b;
        this.b = ksiVar;
        this.c = yraVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    @Override // defpackage.ma5
    public final Object a(zq4 zq4Var) throws XmlPullParserException, IOException {
        Integer numG0;
        String mimeTypeFromExtension;
        Drawable drawable;
        byte b = this.a;
        bo3 bo3Var = bo3.u;
        ksi ksiVar = this.b;
        yra yraVar = this.c;
        String mimeTypeFromExtension2 = null;
        switch (b) {
            case 0:
                String strR0 = ql2.R0(ql2.G0(ul8.C(ksiVar), 1), "/", null, null, null, 62);
                s1g s1gVar = new s1g(new qyc(s06.r0(yraVar.a.getAssets().open(strR0))), yraVar.e, new hh0(strR0));
                if (!xcg.X0(strR0)) {
                    String strV1 = xcg.v1(xcg.v1(strR0, '#'), '?');
                    String strS1 = xcg.s1('.', xcg.s1('/', strV1, strV1), "");
                    if (!xcg.X0(strS1)) {
                        String lowerCase = strS1.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        mimeTypeFromExtension2 = (String) im9.a.get(lowerCase);
                        if (mimeTypeFromExtension2 == null) {
                            mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
                        }
                    }
                }
                return new o1g(s1gVar, mimeTypeFromExtension2, bo3Var);
            case 1:
                String str = ksiVar.a;
                int iU0 = xcg.U0(str, ";base64,", 0, false, 6);
                if (iU0 == -1) {
                    w46.r("invalid data uri: ", ksiVar);
                    return null;
                }
                int iT0 = xcg.T0(str, ':', 0, 6);
                if (iT0 == -1) {
                    w46.r("invalid data uri: ", ksiVar);
                    return null;
                }
                String strSubstring = str.substring(iT0 + 1, iU0);
                byte[] bArrA = zb1.a(zb1.f, str, iU0 + 8, 4);
                dp1 dp1Var = new dp1();
                dp1Var.write(bArrA, 0, bArrA.length);
                return new o1g(ual.b(dp1Var, yraVar.e), strSubstring, bo3.t);
            case 2:
                String str2 = p6b.t;
                String strB = ul8.B(ksiVar);
                if (strB == null) {
                    ds.r("filePath == null");
                    return null;
                }
                p6b p6bVarM = bg2.m(strB);
                ab5 ab5VarA = ual.a(p6bVarM, yraVar.e, null, null, 28);
                String strS2 = xcg.s1('.', p6bVarM.b(), "");
                if (!xcg.X0(strS2)) {
                    String lowerCase2 = strS2.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    mimeTypeFromExtension2 = (String) im9.a.get(lowerCase2);
                    if (mimeTypeFromExtension2 == null) {
                        mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase2);
                    }
                }
                return new o1g(ab5VarA, mimeTypeFromExtension2, bo3Var);
            case 3:
                String str3 = ksiVar.e;
                if (str3 == null) {
                    str3 = "";
                }
                int iT1 = xcg.T0(str3, '!', 0, 6);
                if (iT1 == -1) {
                    w46.r("Invalid jar:file URI: ", ksiVar);
                    return null;
                }
                String str4 = p6b.t;
                p6b p6bVarM2 = bg2.m(str3.substring(0, iT1));
                p6b p6bVarM3 = bg2.m(str3.substring(iT1 + 1, str3.length()));
                mb5 mb5Var = yraVar.e;
                mb5Var.getClass();
                ab5 ab5VarA2 = ual.a(p6bVarM3, qsh.A(p6bVarM2, mb5Var, new bwj((byte) 19, false)), null, null, 28);
                String strS3 = xcg.s1('.', p6bVarM3.b(), "");
                if (!xcg.X0(strS3)) {
                    String lowerCase3 = strS3.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    mimeTypeFromExtension2 = (String) im9.a.get(lowerCase3);
                    if (mimeTypeFromExtension2 == null) {
                        mimeTypeFromExtension2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase3);
                    }
                }
                return new o1g(ab5VarA2, mimeTypeFromExtension2, bo3Var);
            default:
                String str5 = ksiVar.d;
                if (str5 != null) {
                    if (xcg.X0(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        String str6 = (String) ql2.T0(ul8.C(ksiVar));
                        if (str6 == null || (numG0 = edg.G0(10, str6)) == null) {
                            w46.u("Invalid android.resource URI: ", ksiVar);
                            return null;
                        }
                        int iIntValue = numG0.intValue();
                        Context context = yraVar.a;
                        Resources resources = str5.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str5);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        String string = typedValue.string.toString();
                        if (xcg.X0(string)) {
                            mimeTypeFromExtension = null;
                        } else {
                            String strV2 = xcg.v1(xcg.v1(string, '#'), '?');
                            String strS4 = xcg.s1('.', xcg.s1('/', strV2, strV2), "");
                            if (xcg.X0(strS4)) {
                                mimeTypeFromExtension = null;
                            } else {
                                String lowerCase4 = strS4.toLowerCase(Locale.ROOT);
                                lowerCase4.getClass();
                                mimeTypeFromExtension = (String) im9.a.get(lowerCase4);
                                if (mimeTypeFromExtension == null) {
                                    mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase4);
                                }
                            }
                        }
                        if (!e77.i(mimeTypeFromExtension, "text/xml")) {
                            return new o1g(new s1g(new qyc(s06.r0(resources.openRawResource(iIntValue, new TypedValue()))), yraVar.e, new ibd(str5, iIntValue)), mimeTypeFromExtension, bo3Var);
                        }
                        if (str5.equals(context.getPackageName())) {
                            drawable = rpe.O(context, iIntValue);
                            if (drawable == null) {
                                w46.h(bjb.C(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            for (int next = xml.next(); next != 2; next = xml.next()) {
                                if (next == 1) {
                                    throw new XmlPullParserException("No start tag found.");
                                }
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = mbd.a;
                            drawable = resources.getDrawable(iIntValue, theme);
                            if (drawable == null) {
                                w46.h(bjb.C(iIntValue, "Invalid resource ID: "));
                                return null;
                            }
                        }
                        Drawable bitmapDrawable = drawable;
                        Bitmap.Config[] configArr = ewi.a;
                        boolean z = bitmapDrawable instanceof VectorDrawable;
                        if (z) {
                            bitmapDrawable = new BitmapDrawable(context.getResources(), ry1.p(bitmapDrawable, (Bitmap.Config) leg.q0(yraVar, ov6.b), yraVar.b, yraVar.c, (wsf) leg.q0(yraVar, mv6.b), yraVar.d == bpb.t));
                        }
                        return new wu6(qgl.j(bitmapDrawable), z, bo3Var);
                    }
                }
                w46.u("Invalid android.resource URI: ", ksiVar);
                return null;
        }
    }
}
