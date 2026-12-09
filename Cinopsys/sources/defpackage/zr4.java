package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.ExtractedText;
import com.cinopsys.movieshows.R;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zr4 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;

    public static void A(InputStream inputStream, OutputStream outputStream, boolean z) throws IOException {
        try {
            inputStream.getClass();
            outputStream.getClass();
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                } else {
                    outputStream.write(bArr, 0, i);
                }
            }
            if (z) {
                inputStream.close();
            }
        } catch (Throwable th) {
            if (z) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static i97 B(Window window, gpd gpdVar) {
        gpdVar.getClass();
        return new i97(window, gpdVar);
    }

    public static Shader C(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        float f;
        float f2;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        int i;
        TypedArray typedArrayObtainStyledAttributes;
        String name = xmlResourceParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        int[] iArr = mpc.e;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        float f3 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayObtainAttributes.getFloat(8, 0.0f) : 0.0f;
        float f4 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayObtainAttributes.getFloat(9, 0.0f) : 0.0f;
        float f5 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayObtainAttributes.getFloat(10, 0.0f) : 0.0f;
        float f6 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayObtainAttributes.getFloat(11, 0.0f) : 0.0f;
        float f7 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayObtainAttributes.getFloat(3, 0.0f) : 0.0f;
        float f8 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayObtainAttributes.getFloat(4, 0.0f) : 0.0f;
        int i2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayObtainAttributes.getInt(2, 0) : 0;
        int color = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayObtainAttributes.getColor(0, 0) : 0;
        boolean z = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayObtainAttributes.getColor(7, 0) : 0;
        float f9 = f3;
        int color3 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayObtainAttributes.getColor(1, 0) : 0;
        int i3 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayObtainAttributes.getInt(6, 0) : 0;
        float f10 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayObtainAttributes.getFloat(5, 0.0f) : 0.0f;
        typedArrayObtainAttributes.recycle();
        int depth = xmlResourceParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f11 = f10;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlResourceParser.next();
            f = f5;
            if (next == 1) {
                f2 = f6;
                break;
            }
            int depth2 = xmlResourceParser.getDepth();
            f2 = f6;
            if (depth2 < depth && next == 3) {
                break;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                int[] iArr2 = mpc.f;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSet, iArr2);
                    i = 0;
                } else {
                    i = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f12 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f12));
            }
            f5 = f;
            f6 = f2;
        }
        j27 j27Var = arrayList2.size() > 0 ? new j27(arrayList2, arrayList) : null;
        if (j27Var == null) {
            j27Var = z ? new j27(color, color2, color3) : new j27(color, color3);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                return new SweepGradient(f7, f8, (int[]) j27Var.t, (float[]) j27Var.u);
            }
            int[] iArr3 = (int[]) j27Var.t;
            float[] fArr = (float[]) j27Var.u;
            if (i3 != 1) {
                tileMode2 = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            return new LinearGradient(f9, f4, f, f2, iArr3, fArr, tileMode2);
        }
        if (f11 <= 0.0f) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
        int[] iArr4 = (int[]) j27Var.t;
        float[] fArr2 = (float[]) j27Var.u;
        if (i3 != 1) {
            tileMode = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        } else {
            tileMode = Shader.TileMode.REPEAT;
        }
        return new RadialGradient(f7, f8, f11, iArr4, fArr2, tileMode);
    }

    public static vg1 D(zkc zkcVar, Context context, mu5 mu5Var, u54 u54Var) {
        try {
            Object objNewInstance = Class.forName("com.revenuecat.purchases.galaxy.GalaxyBillingWrapper").getDeclaredConstructor(zkc.class, Context.class, mu5.class, u54.class).newInstance(zkcVar, context, mu5Var, u54Var);
            if (objNewInstance instanceof vg1) {
                return (vg1) objNewInstance;
            }
            throw new IllegalStateException("GalaxyBillingWrapper does not implement BillingAbstract");
        } catch (ClassNotFoundException e2) {
            NoClassDefFoundError noClassDefFoundError = new NoClassDefFoundError(e2.getMessage());
            noClassDefFoundError.initCause(e2);
            throw noClassDefFoundError;
        } catch (NoSuchMethodException e3) {
            throw new IllegalStateException("Failed to find GalaxyBillingWrapper constructor. Please ensure that you've declared a dependency on the purchases-galaxy module.", e3);
        } catch (ReflectiveOperationException e4) {
            throw new IllegalStateException("Failed to create GalaxyBillingWrapper", e4);
        }
    }

    public static sr9 E(sr9 sr9Var, lqd lqdVar) {
        lqdVar.getClass();
        return bv3.t(ick.Z(sr9Var, new fw4((byte) 3)), new or4(lqdVar, (byte) 6));
    }

    public static final sr9 F(xj7 xj7Var, uu5 uu5Var) {
        lqd lqdVarA0 = bf3.a0(uu5Var);
        return bf3.c0(E(xj7Var, lqdVarA0), lqdVarA0, false);
    }

    public static final Method G(hg2 hg2Var, String str) {
        if (hg2Var == null) {
            return null;
        }
        String strT1 = xcg.t1(str, '(');
        if (strT1.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + hg2Var + '/' + str);
        }
        Method[] declaredMethods = hg2Var.b().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (e77.i(method.getName(), strT1)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    t(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                t(sb, returnType);
                if (sb.toString().equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    public static final String H(kg2 kg2Var) {
        kg2Var.getClass();
        return kg2Var.c();
    }

    public static final rt6 I(int i, uu5 uu5Var) {
        Resources resources = (Resources) uu5Var.k(st.c);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = new TypedValue();
            uu5Var.t0(objT);
        }
        TypedValue typedValue = (TypedValue) objT;
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        charSequence.getClass();
        boolean zG = uu5Var.g(charSequence.toString());
        Object objT2 = uu5Var.T();
        if (zG || objT2 == jy1Var) {
            Drawable drawable = resources.getDrawable(i, null);
            drawable.getClass();
            objT2 = new hv(((BitmapDrawable) drawable).getBitmap());
            uu5Var.t0(objT2);
        }
        return (rt6) objT2;
    }

    public static jx4 J(int i, int i2, int i3, String str, String str2) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        if (str2 == null) {
            str2 = "unknown";
        }
        return new jx4(i, i2, i3, str, xcg.x1(16, gu3.z(str2)));
    }

    public static WindowInsets K(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, mq5 mq5Var, WindowInsets windowInsets) {
        onApplyWindowInsetsListener.getClass();
        WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(mq5Var, windowInsets);
        windowInsetsOnApplyWindowInsets.getClass();
        return windowInsetsOnApplyWindowInsets;
    }

    public static final Long L(String str) {
        String strF1 = xcg.f1(str, "#");
        if (strF1.length() == 6 && strF1.length() + 1 == str.length()) {
            for (int i = 0; i < strF1.length(); i++) {
                char cCharAt = strF1.charAt(i);
                jn4.y(16);
                int iDigit = Character.digit((int) cCharAt, 16);
                Integer numValueOf = Integer.valueOf(iDigit);
                if (iDigit < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                }
            }
            jn4.y(16);
            return Long.valueOf(Long.parseLong(strF1, 16) | 4278190080L);
        }
        return null;
    }

    public static final long M(vz6 vz6Var, dsa dsaVar, uz6 uz6Var, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits = vz6Var.g;
        if (dsaVar != null) {
            int i = uz6Var.a;
            if (i == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            } else if (i == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            jFloatToRawIntBits = dsaVar == dsa.t ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
        }
        long jH = rma.h(N(vz6Var, dsaVar, uz6Var), jFloatToRawIntBits);
        if (z || !vz6Var.j) {
            return jH;
        }
        return 0L;
    }

    public static final long N(vz6 vz6Var, dsa dsaVar, uz6 uz6Var) {
        float fIntBitsToFloat;
        if (dsaVar == null) {
            return vz6Var.c;
        }
        int i = uz6Var.a;
        if (i == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (vz6Var.c >> 32));
        } else {
            if (i != 2) {
                return vz6Var.c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (vz6Var.c & 4294967295L));
        }
        return dsaVar == dsa.t ? ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32 : ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void O(cz2 cz2Var, la3 la3Var) {
        mx5 mx5Var;
        if (la3Var instanceof mx5) {
            mx5Var = (mx5) la3Var;
            int i = mx5Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                mx5Var.w = i - Integer.MIN_VALUE;
            } else {
                mx5Var = new mx5(la3Var);
            }
        } else {
            mx5Var = new mx5(la3Var);
        }
        Object obj = mx5Var.v;
        int i2 = mx5Var.w;
        if (i2 != 0) {
            if (i2 == 1) {
                throw lra.f(obj);
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return;
        }
        d26.N(obj);
        yb3 yb3Var = mx5Var.t;
        yb3Var.getClass();
        tc0 tc0Var = (tc0) yb3Var.R(g.D);
        if (tc0Var == null) {
            ds.r("provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance");
        } else {
            mx5Var.w = 1;
            tc0Var.a(cz2Var, mx5Var);
        }
    }

    public static void P(MediaMetadataRetriever mediaMetadataRetriever, n05 n05Var) {
        mediaMetadataRetriever.setDataSource(n05Var);
    }

    public static final boolean Q(on4 on4Var) {
        if (on4Var instanceof sn4) {
            return true;
        }
        if (on4Var instanceof bo4) {
            ArrayList arrayList = ((bo4) on4Var).c;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (Q((on4) obj)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final sr9 R(uu5 uu5Var, sr9 sr9Var) {
        sr9Var.getClass();
        lqd lqdVarA0 = bf3.a0(uu5Var);
        Object objT = uu5Var.T();
        byte b2 = 0;
        if (objT == a13.a) {
            objT = gzf.a(new e35(lqdVarA0, b2));
            uu5Var.t0(objT);
        }
        boolean zBooleanValue = ((Boolean) ((d5g) objT).getValue()).booleanValue();
        sr9 sr9VarT = pr9.q;
        if (zBooleanValue) {
            sr9VarT = bv3.t(ick.Z(sr9VarT, new fw4((byte) 4)), new fw4((byte) 5));
        }
        return bf3.c0(sr9Var.K(sr9VarT), lqdVarA0, false);
    }

    public static final ExtractedText S(c4h c4hVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = c4hVar.a.t;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = c4hVar.b;
        extractedText.selectionStart = h5h.g(j);
        extractedText.selectionEnd = h5h.f(j);
        extractedText.flags = !xcg.L0(c4hVar.a.t, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final void a(long j, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(307204555);
        if (uu5Var.Y(i & 1, (i & 19) != 18)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new y77(j, e4aVar, (ja3) null);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new et6((byte) 11);
                uu5Var.t0(objT3);
            }
            ul8.d(zBooleanValue, a8e.a(pr9.q, (gt5) objT3), qr4.h(ayc.e0(0.5f, 200.0f, null, 4), 0.0f, 6).a(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2)), null, null, ul8.N(-1518091789, new i20(cz2Var, (byte) 3), uu5Var), uu5Var, 196608, 24);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new u77(j, cz2Var, i);
        }
    }

    public static final void b(String str, List list, List list2, gt5 gt5Var, boolean z, uu5 uu5Var, int i, int i2) {
        boolean z2;
        int i3;
        uu5 uu5Var2;
        uu5 uu5Var3 = uu5Var;
        str.getClass();
        list.getClass();
        list2.getClass();
        gt5Var.getClass();
        uu5Var3.k0(1959731169);
        int i4 = i | (uu5Var3.g(str) ? 4 : 2) | (uu5Var3.g(list) ? 32 : 16) | (uu5Var3.g(list2) ? 256 : 128) | (uu5Var3.i(gt5Var) ? 2048 : 1024);
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 = i4 | 24576;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (uu5Var3.h(z2) ? 16384 : 8192);
        }
        if (uu5Var3.Y(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z3 = i5 != 0 ? false : z2;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(ci7.l0);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, bo2VarA);
            tl8.P(akd.x, uu5Var3, scbVarM);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, z3 ? 2.0f : 8.0f, 7), 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.i, uu5Var, (i3 & 14) | 1572864, 0, 131004);
            if (z3) {
                uu5Var.i0(2031586628);
                r4h.b(ual.d0(R.string.filter_exclude_hint, uu5Var), leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.i0(2031860823);
                uu5Var2.r(false);
            }
            boolean z4 = z3;
            uu5Var3 = uu5Var;
            dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1007908070, new ld0(list, list2, ual.d0(R.string.filter_state_included, uu5Var2), ual.d0(R.string.filter_state_excluded, uu5Var2), gt5Var, z4), uu5Var2), uu5Var3, 1573296, 57);
            uu5Var3.r(true);
            z2 = z4;
        } else {
            uu5Var3.b0();
        }
        f0d f0dVarW = uu5Var3.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vr3(str, list, list2, gt5Var, z2, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(int i, uu5 uu5Var) {
        byte b2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1844916874);
        if (uu5Var2.Y(i & 1, i != 0)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var2.T();
            byte b3 = 2;
            ja3 ja3Var = null;
            if (objT2 == jy1Var) {
                objT2 = new wd(e4aVar, ja3Var, b3);
                uu5Var2.t0(objT2);
            }
            woi woiVar = woi.a;
            jn4.h((ut5) objT2, uu5Var2, woiVar);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.d(pr9Var, 1.0f), 32.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            wr4 wr4VarF = qr4.f(ayc.o0(400, 0, null, 6), 0.0f, 2);
            tji tjiVarO0 = ayc.o0(400, 0, null, 6);
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new et6((byte) 13);
                uu5Var2.t0(objT3);
            }
            ul8.f(zBooleanValue, null, wr4VarF.a(qr4.n(tjiVarO0, (gt5) objT3)), null, null, d77.P, uu5Var, 1575942, 26);
            ayc.k(uu5Var, ttf.h(pr9Var, 36.0f));
            r(k2a.F(), -219507188563968L, ual.d0(R.string.intro_value_tracker_title, uu5Var), ual.d0(R.string.intro_value_tracker_desc, uu5Var), 1.0f, 200, uu5Var, 221184);
            ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
            jw6 jw6VarB = nsh.b;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Rounded.VideocamOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(21.0f, 14.2f);
                q6bVar.n(8.91f);
                q6bVar.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
                q6bVar.h(17.0f, 10.5f);
                q6bVar.n(7.0f);
                q6bVar.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                q6bVar.g(-5.61f);
                q6bVar.i(8.91f, 8.91f);
                q6bVar.e(0.62f, 0.63f, 1.7f, 0.18f, 1.7f, -0.71f);
                q6bVar.c();
                q6bVar.j(2.71f, 2.56f);
                q6bVar.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                q6bVar.h(4.73f, 6.0f);
                q6bVar.f(4.0f);
                q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                q6bVar.o(10.0f);
                q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                q6bVar.g(12.0f);
                q6bVar.e(0.21f, 0.0f, 0.39f, -0.08f, 0.55f, -0.18f);
                q6bVar.i(2.48f, 2.48f);
                q6bVar.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                q6bVar.h(4.12f, 2.56f);
                q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                nsh.b = jw6VarB;
            }
            zk4 zk4Var = sl8.a;
            r(jw6VarB, ((pl8) uu5Var.k(zk4Var)).a.w, ual.d0(R.string.intro_not_streaming_title, uu5Var), ual.d0(R.string.intro_not_streaming_desc, uu5Var), 0.3f, 400, uu5Var, 221184);
            ayc.k(uu5Var, ttf.h(pr9Var, 32.0f));
            Object objT4 = uu5Var.T();
            if (objT4 == jy1Var) {
                objT4 = bf3.a(0.0f);
                uu5Var.t0(objT4);
            }
            yz yzVar = (yz) objT4;
            boolean zI = uu5Var.i(yzVar);
            Object objT5 = uu5Var.T();
            if (zI || objT5 == jy1Var) {
                b2 = 1;
                objT5 = new cm1(yzVar, ja3Var, b2);
                uu5Var.t0(objT5);
            } else {
                b2 = 1;
            }
            jn4.h((ut5) objT5, uu5Var, woiVar);
            uu5Var.i0(245793720);
            z30 z30Var = new z30();
            z30Var.d(ual.d0(R.string.intro_disclaimer_footer_1, uu5Var));
            int i2 = z30Var.i(new f2g(-219507188563968L, 0L, po5.A, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530));
            try {
                z30Var.d(ual.d0(R.string.intro_disclaimer_footer_bold, uu5Var));
                z30Var.g(i2);
                z30Var.d(ual.d0(R.string.intro_disclaimer_footer_2, uu5Var));
                b40 b40VarJ = z30Var.j();
                uu5Var.r(false);
                r4h.c(b40VarJ, h8e.k(pr9Var, ((Number) yzVar.d()).floatValue()), ((pl8) uu5Var.k(zk4Var)).a.s, 0L, null, 0L, new xyg(3), 0L, 0, false, 0, 0, null, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 261112);
                uu5Var2 = uu5Var;
                bvc.s(pr9Var, 160.0f, uu5Var2, b2);
            } catch (Throwable th) {
                z30Var.g(i2);
                throw th;
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qj3(i, (byte) 24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    public static final void d(Integer num, Double d2, String str, wv0 wv0Var, boolean z, uu5 uu5Var, int i) {
        int i2;
        String str2;
        uu5 uu5Var2;
        ?? r1;
        pr9 pr9Var;
        boolean z2;
        uu5 uu5Var3;
        uu5 uu5Var4;
        uu5 uu5Var5;
        uu5 uu5Var6;
        uu5 uu5Var7;
        o37 o37VarE;
        uu5 uu5Var8 = uu5Var;
        uu5Var8.k0(-1402393046);
        if ((i & 6) == 0) {
            i2 = (uu5Var8.g(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var8.g(d2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i2 |= uu5Var8.g(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var8.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var8.h(z) ? 16384 : 8192;
        }
        if (uu5Var8.Y(i2 & 1, (i2 & 9363) != 9362)) {
            fw0 fw0VarO = e77.O(wv0Var);
            qg1 qg1Var = xe8.E;
            ee0 ee0Var = new ee0(4.0f, true, new ds());
            pr9 pr9Var2 = pr9.q;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var8, 54);
            int iHashCode = Long.hashCode(uu5Var8.U);
            scb scbVarM = uu5Var8.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var8, pr9Var2);
            u03.d.getClass();
            et5 et5Var = ci7.l0;
            uu5Var8.m0();
            if (uu5Var8.T) {
                uu5Var8.l(et5Var);
            } else {
                uu5Var8.w0();
            }
            tl8.P(akd.y, uu5Var8, xhdVarA);
            tl8.P(akd.x, uu5Var8, scbVarM);
            tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode));
            tl8.K(uu5Var8);
            tl8.P(akd.w, uu5Var8, sr9VarF0);
            if (num == null) {
                uu5Var8.i0(180842402);
                uu5Var8.r(false);
                r1 = 0;
                z2 = false;
                pr9Var = pr9Var2;
                uu5Var3 = uu5Var8;
            } else {
                uu5Var8.i0(180842403);
                String strT = lyb.t(num.intValue(), 2, 0, uu5Var8, true);
                egc egcVar = sl8.a;
                t5h t5hVar = ((pl8) uu5Var8.k(egcVar)).b.o;
                long j = ((pl8) uu5Var8.k(egcVar)).a.s;
                r1 = 0;
                pr9Var = pr9Var2;
                r4h.b(strT, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
                uu5 uu5Var9 = uu5Var;
                uu5Var9.r(false);
                z2 = true;
                uu5Var3 = uu5Var9;
            }
            if (d2 == null) {
                uu5Var3.i0(181161454);
                uu5Var3.r(r1);
                uu5Var5 = uu5Var3;
            } else {
                uu5Var3.i0(181161455);
                double dDoubleValue = d2.doubleValue();
                if (z2) {
                    uu5Var3.i0(-2121687914);
                    zk4 zk4Var = sl8.a;
                    r4h.b("·", null, ((pl8) uu5Var3.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.o, uu5Var, 6, 0, 131066);
                    uu5 uu5Var10 = uu5Var;
                    uu5Var10.r(r1);
                    uu5Var4 = uu5Var10;
                } else {
                    uu5Var3.i0(-2121490475);
                    uu5Var3.r(r1);
                    uu5Var4 = uu5Var3;
                }
                rs6.b(ck7.O(fw0VarO.a, r1, uu5Var4), ual.d0(fw0VarO.b, uu5Var4), ttf.p(pr9Var, 12.0f), e77.G(fw0VarO, uu5Var4), uu5Var4, 392);
                String str3 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                egc egcVar2 = sl8.a;
                r4h.b(str3, null, ((pl8) uu5Var4.k(egcVar2)).a.s, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(egcVar2)).b.o, uu5Var, 1572864, 0, 131002);
                uu5 uu5Var11 = uu5Var;
                uu5Var11.r(r1);
                z2 = true;
                uu5Var5 = uu5Var11;
            }
            str2.getClass();
            gu3 gu3Var = gu3.a;
            String strJ = null;
            if (!gu3.s(str2) && !gu3.p(str2) && (o37VarE = gu3.E(str2)) != null) {
                strJ = gu3.j(o37VarE, gu3.c ? "HH:mm" : gu3.u("h:mm a", "hmm"));
            }
            if (!z || strJ == null) {
                uu5Var5.i0(182597468);
                uu5Var5.r(r1);
                uu5Var6 = uu5Var5;
            } else {
                uu5Var5.i0(182119851);
                if (z2) {
                    uu5Var5.i0(182158570);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b("·", null, wl2.c(0.7f, ((pl8) uu5Var5.k(zk4Var2)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var2)).b.o, uu5Var, 6, 0, 131066);
                    uu5 uu5Var12 = uu5Var;
                    uu5Var12.r(r1);
                    uu5Var7 = uu5Var12;
                } else {
                    uu5Var5.i0(182374268);
                    uu5Var5.r(r1);
                    uu5Var7 = uu5Var5;
                }
                egc egcVar3 = sl8.a;
                r4h.b(strJ, null, wl2.c(0.7f, ((pl8) uu5Var7.k(egcVar3)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(egcVar3)).b.o, uu5Var, 0, 0, 131066);
                uu5 uu5Var13 = uu5Var;
                uu5Var13.r(r1);
                uu5Var6 = uu5Var13;
            }
            uu5Var6.r(true);
            uu5Var2 = uu5Var6;
        } else {
            uu5Var8.b0();
            uu5Var2 = uu5Var8;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1((byte) 1, i, (Object) num, (Object) d2, (Object) str2, (Object) wv0Var, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01da  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    public static final void e(boolean z, ry1 ry1Var, final String str, final boolean z2, final boolean z3, xqe xqeVar, final gt5 gt5Var, final gt5 gt5Var2, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, final euh euhVar, final et5 et5Var3, final et5 et5Var4, uu5 uu5Var, int i) {
        ry1 ry1Var2;
        uu5 uu5Var2;
        xqe xqeVar2;
        sr9 sr9Var2;
        l15 l15Var;
        f0d f0dVar;
        xqe xqeVarJ;
        int i2;
        sr9 sr9Var3;
        int i3;
        int i4;
        String str2;
        String strE0;
        boolean z4;
        boolean z5;
        Object objT;
        gt5Var.getClass();
        gt5Var2.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(258461309);
        int i5 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.i(ry1Var) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | 65536 | (uu5Var.i(gt5Var) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.i(et5Var) ? 67108864 : 33554432) | (uu5Var.i(et5Var2) ? 536870912 : 268435456);
        final boolean z6 = false;
        if (uu5Var.Y(i5 & 1, ((i5 & 306783379) == 306783378 && ((((6 | (uu5Var.i(euhVar) ? ' ' : (char) 16)) | (uu5Var.i(et5Var3) ? 256 : 128)) | (uu5Var.i(et5Var4) ? (char) 2048 : (char) 1024)) & 1171) == 1170) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                xqeVarJ = i53.J(6, 2, null, uu5Var);
                i2 = i5 & (-458753);
                sr9Var3 = pr9.q;
            } else {
                uu5Var.b0();
                i2 = i5 & (-458753);
                xqeVarJ = xqeVar;
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            if (z) {
                ry1Var2 = ry1Var;
                xqe xqeVar3 = xqeVarJ;
                sr9 sr9Var4 = sr9Var3;
                if (ry1Var2 instanceof hp2) {
                    i3 = -726765087;
                    i4 = R.string.new_comment;
                } else {
                    if (ry1Var2 instanceof ip2) {
                        uu5Var.i0(-1054804521);
                        oei oeiVar = ((ip2) ry1Var2).i.m;
                        if (oeiVar == null || (str2 = oeiVar.a) == null) {
                            str2 = "";
                        }
                        strE0 = ual.e0(R.string.replying_to, new Object[]{str2}, uu5Var);
                        uu5Var.r(false);
                    } else {
                        if (!(ry1Var2 instanceof gp2)) {
                            throw q8k.g(-726766498, uu5Var, false);
                        }
                        i3 = -726756987;
                        i4 = R.string.editing_comment;
                    }
                    final boolean z7 = ((!xcg.X0(str) && euhVar == null) || z3 || ez1.F(ry1Var2, str, z2, euhVar)) ? false : true;
                    if (cf4.b(((Configuration) uu5Var.k(st.a)).screenHeightDp, 500.0f) < 0) {
                        z6 = true;
                    }
                    z3g z3gVarS = c6e.S(24.0f);
                    long j = ((pl8) uu5Var.k(sl8.a)).a.I;
                    if ((57344 & i2) == 16384) {
                        z4 = true;
                    } else {
                        z4 = z6;
                    }
                    z5 = z4 | ((i2 & 1879048192) == 536870912);
                    objT = uu5Var.T();
                    byte b2 = 7;
                    if (z5 || objT == a13.a) {
                        objT = new k20((byte) 7, et5Var2, z3);
                        uu5Var.t0(objT);
                    }
                    final String str3 = strE0;
                    uu5Var2 = uu5Var;
                    qf2.a((et5) objT, sr9Var4, xqeVar3, j, z3gVarS, null, new qj3(b2), ul8.N(1078259204, new vt5() { // from class: m15
                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            za7 za7Var;
                            cz2 cz2VarN;
                            float f;
                            pr9 pr9Var;
                            uu5 uu5Var3 = (uu5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((do2) obj).getClass();
                            if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                pr9 pr9Var2 = pr9.q;
                                sr9 sr9VarN = hoe.N(ttf.x(ttf.f(pr9Var2, 1.0f), 3));
                                boolean z8 = z6;
                                sr9 sr9VarJ0 = leg.J0(sr9VarN, 0.0f, 0.0f, 0.0f, z8 ? 8.0f : 16.0f, 7);
                                be0 be0Var = jn4.c;
                                pg1 pg1Var = xe8.G;
                                bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                                int iHashCode = Long.hashCode(uu5Var3.U);
                                scb scbVarM = uu5Var3.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarJ0);
                                u03.d.getClass();
                                uu5Var3.m0();
                                boolean z9 = uu5Var3.T;
                                za7 za7Var2 = ci7.l0;
                                if (z9) {
                                    uu5Var3.l(za7Var2);
                                } else {
                                    uu5Var3.w0();
                                }
                                e00 e00Var = akd.y;
                                tl8.P(e00Var, uu5Var3, bo2VarA);
                                e00 e00Var2 = akd.x;
                                tl8.P(e00Var2, uu5Var3, scbVarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                e00 e00Var3 = akd.z;
                                tl8.P(e00Var3, uu5Var3, numValueOf);
                                tl8.K(uu5Var3);
                                e00 e00Var4 = akd.w;
                                tl8.P(e00Var4, uu5Var3, sr9VarF0);
                                sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                                bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                                int iHashCode2 = Long.hashCode(uu5Var3.U);
                                scb scbVarM2 = uu5Var3.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var2);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, bo2VarA2);
                                tl8.P(e00Var2, uu5Var3, scbVarM2);
                                tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF1);
                                if (z8) {
                                    uu5Var3.i0(1336807090);
                                    uu5Var3.r(false);
                                } else {
                                    uu5Var3.i0(1336301604);
                                    tn1.a(0, uu5Var3, v76.w(dtk.g(ttf.h(ttf.t(leg.H0(pr9Var2, 0.0f, 12.0f, 1).K(new tk6(xe8.H)), 40.0f), 4.0f), khd.a), wl2.c(0.4f, ((pl8) uu5Var3.k(sl8.a)).a.s), qt.e));
                                    uu5Var3.r(false);
                                }
                                sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var2, 1.0f), 8.0f, 4.0f);
                                xe8 xe8Var = jn4.g;
                                qg1 qg1Var = xe8.E;
                                xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var3, 54);
                                int iHashCode3 = Long.hashCode(uu5Var3.U);
                                scb scbVarM3 = uu5Var3.m();
                                sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarG0);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var2);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, xhdVarA);
                                tl8.P(e00Var2, uu5Var3, scbVarM3);
                                tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF2);
                                boolean z10 = z3;
                                boolean zH = uu5Var3.h(z10);
                                et5 et5Var5 = et5Var2;
                                boolean zG = zH | uu5Var3.g(et5Var5);
                                Object objT2 = uu5Var3.T();
                                if (zG || objT2 == a13.a) {
                                    objT2 = new k20((byte) 8, et5Var5, z10);
                                    uu5Var3.t0(objT2);
                                }
                                boolean z11 = !z10;
                                rpe.y((et5) objT2, null, z11, null, null, null, dok.F, uu5Var3, 805306368, 506);
                                r4h.b(str3, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).h, uu5Var3, 1572864, 0, 131006);
                                s1b s1bVar = qr1.a;
                                rpe.j(et5Var, null, z7, new z3g(20.0f, 20.0f, 20.0f, 20.0f), qr1.b(akd.n(uu5Var3).a, 0L, wl2.c(0.4f, akd.n(uu5Var3).a), 0L, uu5Var3, 10), null, null, null, null, ul8.N(-2053764540, new u10((byte) 6, z10), uu5Var3), uu5Var3, 805306368, 482);
                                uu5Var3.r(true);
                                jz1.l(null, 0.0f, wl2.c(0.5f, akd.n(uu5Var3).B), uu5Var3, 0, 3);
                                uu5Var3.r(true);
                                sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var2, 1.0f), false), bf3.a0(uu5Var3), true);
                                bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                                int iHashCode4 = Long.hashCode(uu5Var3.U);
                                scb scbVarM4 = uu5Var3.m();
                                sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarC0);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    za7Var = za7Var2;
                                    uu5Var3.l(za7Var);
                                } else {
                                    za7Var = za7Var2;
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, bo2VarA3);
                                tl8.P(e00Var2, uu5Var3, scbVarM4);
                                tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF3);
                                ayc.k(uu5Var3, ttf.h(pr9Var2, 16.0f));
                                sr9 sr9VarH0 = leg.H0(pr9Var2, 20.0f, 0.0f, 2);
                                sr9 sr9VarH = ttf.h(pr9Var2, 200.0f);
                                et5 et5Var6 = et5Var3;
                                if (et5Var6 == null) {
                                    uu5Var3.i0(36451057);
                                    uu5Var3.r(false);
                                    cz2VarN = null;
                                } else {
                                    uu5Var3.i0(36451058);
                                    cz2VarN = ul8.N(-1709746741, new o21(et5Var6, z10), uu5Var3);
                                    uu5Var3.r(false);
                                }
                                za7 za7Var3 = za7Var;
                                ez1.a(str, gt5Var, z11, sr9VarH0, sr9VarH, g.l(0L, 0L, 0L, 0L, akd.n(uu5Var3).a, akd.n(uu5Var3).B, 0L, uu5Var3, 2147477503), cz2VarN, uu5Var3, 27648, 0);
                                euh euhVar2 = euhVar;
                                if (euhVar2 != null) {
                                    uu5Var3.i0(37294382);
                                    f = 20.0f;
                                    pr9Var = pr9Var2;
                                    hz1.v(euhVar2, et5Var4, leg.J0(pr9Var2, 20.0f, 12.0f, 20.0f, 0.0f, 8), 140.0f, uu5Var3, 3072, 0);
                                    uu5Var3.r(false);
                                } else {
                                    f = 20.0f;
                                    pr9Var = pr9Var2;
                                    uu5Var3.i0(37570747);
                                    uu5Var3.r(false);
                                }
                                sr9 sr9VarH1 = leg.H0(cg5.d(pr9Var, 16.0f, uu5Var3, pr9Var, 1.0f), f, 0.0f, 2);
                                xhd xhdVarA2 = uhd.a(xe8Var, qg1Var, uu5Var3, 54);
                                int iHashCode5 = Long.hashCode(uu5Var3.U);
                                scb scbVarM5 = uu5Var3.m();
                                sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarH1);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var3);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, xhdVarA2);
                                tl8.P(e00Var2, uu5Var3, scbVarM5);
                                tb2.x(iHashCode5, uu5Var3, e00Var3, uu5Var3);
                                xj7 xj7VarH = bvc.h(uu5Var3, sr9VarF4, e00Var4, 1.0f, true);
                                bo2 bo2VarA4 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                                int iHashCode6 = Long.hashCode(uu5Var3.U);
                                scb scbVarM6 = uu5Var3.m();
                                sr9 sr9VarF5 = v7h.f0(uu5Var3, xj7VarH);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var3);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, bo2VarA4);
                                tl8.P(e00Var2, uu5Var3, scbVarM6);
                                tb2.x(iHashCode6, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF5);
                                r4h.b(ual.d0(R.string.contains_spoilers, uu5Var3), null, akd.n(uu5Var3).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).k, uu5Var3, 1572864, 0, 131002);
                                r4h.b(ual.d0(R.string.spoiler_description, uu5Var3), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).l, uu5Var3, 0, 0, 131066);
                                uu5Var3.r(true);
                                ayc.k(uu5Var3, ttf.t(pr9Var, 12.0f));
                                hoe.s(z2, gt5Var2, null, z11, h7e.K(akd.n(uu5Var3).b, akd.n(uu5Var3).a, 0L, 0L, uu5Var3, 65532), uu5Var3, 0, 76);
                                lra.x(uu5Var3, true, true, true);
                            } else {
                                uu5Var3.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var2, 12779568, 0);
                    xqeVar2 = xqeVar3;
                    sr9Var2 = sr9Var4;
                }
                strE0 = cg5.l(uu5Var, i3, i4, uu5Var, false);
                if (!xcg.X0(str)) {
                }
                if (cf4.b(((Configuration) uu5Var.k(st.a)).screenHeightDp, 500.0f) < 0) {
                    z6 = true;
                }
                z3g z3gVarS2 = c6e.S(24.0f);
                long j2 = ((pl8) uu5Var.k(sl8.a)).a.I;
                if ((57344 & i2) == 16384) {
                    z4 = true;
                } else {
                    z4 = z6;
                }
                z5 = z4 | ((i2 & 1879048192) == 536870912);
                objT = uu5Var.T();
                byte b3 = 7;
                if (z5) {
                    objT = new k20((byte) 7, et5Var2, z3);
                    uu5Var.t0(objT);
                } else {
                    objT = new k20((byte) 7, et5Var2, z3);
                    uu5Var.t0(objT);
                }
                final String str4 = strE0;
                uu5Var2 = uu5Var;
                qf2.a((et5) objT, sr9Var4, xqeVar3, j2, z3gVarS2, null, new qj3(b3), ul8.N(1078259204, new vt5() { // from class: m15
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        za7 za7Var;
                        cz2 cz2VarN;
                        float f;
                        pr9 pr9Var;
                        uu5 uu5Var3 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((do2) obj).getClass();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var2 = pr9.q;
                            sr9 sr9VarN = hoe.N(ttf.x(ttf.f(pr9Var2, 1.0f), 3));
                            boolean z8 = z6;
                            sr9 sr9VarJ0 = leg.J0(sr9VarN, 0.0f, 0.0f, 0.0f, z8 ? 8.0f : 16.0f, 7);
                            be0 be0Var = jn4.c;
                            pg1 pg1Var = xe8.G;
                            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                            int iHashCode = Long.hashCode(uu5Var3.U);
                            scb scbVarM = uu5Var3.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarJ0);
                            u03.d.getClass();
                            uu5Var3.m0();
                            boolean z9 = uu5Var3.T;
                            za7 za7Var2 = ci7.l0;
                            if (z9) {
                                uu5Var3.l(za7Var2);
                            } else {
                                uu5Var3.w0();
                            }
                            e00 e00Var = akd.y;
                            tl8.P(e00Var, uu5Var3, bo2VarA);
                            e00 e00Var2 = akd.x;
                            tl8.P(e00Var2, uu5Var3, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var3 = akd.z;
                            tl8.P(e00Var3, uu5Var3, numValueOf);
                            tl8.K(uu5Var3);
                            e00 e00Var4 = akd.w;
                            tl8.P(e00Var4, uu5Var3, sr9VarF0);
                            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                            int iHashCode2 = Long.hashCode(uu5Var3.U);
                            scb scbVarM2 = uu5Var3.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var2);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, bo2VarA2);
                            tl8.P(e00Var2, uu5Var3, scbVarM2);
                            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF1);
                            if (z8) {
                                uu5Var3.i0(1336807090);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(1336301604);
                                tn1.a(0, uu5Var3, v76.w(dtk.g(ttf.h(ttf.t(leg.H0(pr9Var2, 0.0f, 12.0f, 1).K(new tk6(xe8.H)), 40.0f), 4.0f), khd.a), wl2.c(0.4f, ((pl8) uu5Var3.k(sl8.a)).a.s), qt.e));
                                uu5Var3.r(false);
                            }
                            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var2, 1.0f), 8.0f, 4.0f);
                            xe8 xe8Var = jn4.g;
                            qg1 qg1Var = xe8.E;
                            xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var3, 54);
                            int iHashCode3 = Long.hashCode(uu5Var3.U);
                            scb scbVarM3 = uu5Var3.m();
                            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarG0);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var2);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, xhdVarA);
                            tl8.P(e00Var2, uu5Var3, scbVarM3);
                            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF2);
                            boolean z10 = z3;
                            boolean zH = uu5Var3.h(z10);
                            et5 et5Var5 = et5Var2;
                            boolean zG = zH | uu5Var3.g(et5Var5);
                            Object objT2 = uu5Var3.T();
                            if (zG || objT2 == a13.a) {
                                objT2 = new k20((byte) 8, et5Var5, z10);
                                uu5Var3.t0(objT2);
                            }
                            boolean z11 = !z10;
                            rpe.y((et5) objT2, null, z11, null, null, null, dok.F, uu5Var3, 805306368, 506);
                            r4h.b(str4, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).h, uu5Var3, 1572864, 0, 131006);
                            s1b s1bVar = qr1.a;
                            rpe.j(et5Var, null, z7, new z3g(20.0f, 20.0f, 20.0f, 20.0f), qr1.b(akd.n(uu5Var3).a, 0L, wl2.c(0.4f, akd.n(uu5Var3).a), 0L, uu5Var3, 10), null, null, null, null, ul8.N(-2053764540, new u10((byte) 6, z10), uu5Var3), uu5Var3, 805306368, 482);
                            uu5Var3.r(true);
                            jz1.l(null, 0.0f, wl2.c(0.5f, akd.n(uu5Var3).B), uu5Var3, 0, 3);
                            uu5Var3.r(true);
                            sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var2, 1.0f), false), bf3.a0(uu5Var3), true);
                            bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                            int iHashCode4 = Long.hashCode(uu5Var3.U);
                            scb scbVarM4 = uu5Var3.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarC0);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                za7Var = za7Var2;
                                uu5Var3.l(za7Var);
                            } else {
                                za7Var = za7Var2;
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, bo2VarA3);
                            tl8.P(e00Var2, uu5Var3, scbVarM4);
                            tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF3);
                            ayc.k(uu5Var3, ttf.h(pr9Var2, 16.0f));
                            sr9 sr9VarH0 = leg.H0(pr9Var2, 20.0f, 0.0f, 2);
                            sr9 sr9VarH = ttf.h(pr9Var2, 200.0f);
                            et5 et5Var6 = et5Var3;
                            if (et5Var6 == null) {
                                uu5Var3.i0(36451057);
                                uu5Var3.r(false);
                                cz2VarN = null;
                            } else {
                                uu5Var3.i0(36451058);
                                cz2VarN = ul8.N(-1709746741, new o21(et5Var6, z10), uu5Var3);
                                uu5Var3.r(false);
                            }
                            za7 za7Var3 = za7Var;
                            ez1.a(str, gt5Var, z11, sr9VarH0, sr9VarH, g.l(0L, 0L, 0L, 0L, akd.n(uu5Var3).a, akd.n(uu5Var3).B, 0L, uu5Var3, 2147477503), cz2VarN, uu5Var3, 27648, 0);
                            euh euhVar2 = euhVar;
                            if (euhVar2 != null) {
                                uu5Var3.i0(37294382);
                                f = 20.0f;
                                pr9Var = pr9Var2;
                                hz1.v(euhVar2, et5Var4, leg.J0(pr9Var2, 20.0f, 12.0f, 20.0f, 0.0f, 8), 140.0f, uu5Var3, 3072, 0);
                                uu5Var3.r(false);
                            } else {
                                f = 20.0f;
                                pr9Var = pr9Var2;
                                uu5Var3.i0(37570747);
                                uu5Var3.r(false);
                            }
                            sr9 sr9VarH1 = leg.H0(cg5.d(pr9Var, 16.0f, uu5Var3, pr9Var, 1.0f), f, 0.0f, 2);
                            xhd xhdVarA2 = uhd.a(xe8Var, qg1Var, uu5Var3, 54);
                            int iHashCode5 = Long.hashCode(uu5Var3.U);
                            scb scbVarM5 = uu5Var3.m();
                            sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarH1);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var3);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, xhdVarA2);
                            tl8.P(e00Var2, uu5Var3, scbVarM5);
                            tb2.x(iHashCode5, uu5Var3, e00Var3, uu5Var3);
                            xj7 xj7VarH = bvc.h(uu5Var3, sr9VarF4, e00Var4, 1.0f, true);
                            bo2 bo2VarA4 = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                            int iHashCode6 = Long.hashCode(uu5Var3.U);
                            scb scbVarM6 = uu5Var3.m();
                            sr9 sr9VarF5 = v7h.f0(uu5Var3, xj7VarH);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var3);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, bo2VarA4);
                            tl8.P(e00Var2, uu5Var3, scbVarM6);
                            tb2.x(iHashCode6, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF5);
                            r4h.b(ual.d0(R.string.contains_spoilers, uu5Var3), null, akd.n(uu5Var3).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).k, uu5Var3, 1572864, 0, 131002);
                            r4h.b(ual.d0(R.string.spoiler_description, uu5Var3), null, akd.n(uu5Var3).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).l, uu5Var3, 0, 0, 131066);
                            uu5Var3.r(true);
                            ayc.k(uu5Var3, ttf.t(pr9Var, 12.0f));
                            hoe.s(z2, gt5Var2, null, z11, h7e.K(akd.n(uu5Var3).b, akd.n(uu5Var3).a, 0L, 0L, uu5Var3, 65532), uu5Var3, 0, 76);
                            lra.x(uu5Var3, true, true, true);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var2, 12779568, 0);
                xqeVar2 = xqeVar3;
                sr9Var2 = sr9Var4;
            } else {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                l15Var = new l15(z, ry1Var, str, z2, z3, xqeVarJ, gt5Var, gt5Var2, et5Var, et5Var2, sr9Var3, euhVar, et5Var3, et5Var4, i, (byte) 0);
                f0dVar = f0dVarW;
            }
            f0dVar.d = l15Var;
        }
        ry1Var2 = ry1Var;
        uu5Var2 = uu5Var;
        uu5Var2.b0();
        xqeVar2 = xqeVar;
        sr9Var2 = sr9Var;
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            l15Var = new l15(z, ry1Var2, str, z2, z3, xqeVar2, gt5Var, gt5Var2, et5Var, et5Var2, sr9Var2, euhVar, et5Var3, et5Var4, i, (byte) 1);
            f0dVar = f0dVarW2;
            f0dVar.d = l15Var;
        }
    }

    public static final void f(jw6 jw6Var, long j, String str, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-313709930);
        int i2 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.f(j) ? 32 : 16) | (uu5Var2.g(str) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            qg1 qg1Var = xe8.E;
            ee0 ee0Var = new ee0(16.0f, true, new ds());
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(pr9Var, 48.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            rs6.a(jw6Var, null, ttf.p(pr9Var, 48.0f), j, uu5Var2, ((i2 << 6) & 7168) | (i2 & 14) | 432, 0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.o, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, (i2 >> 6) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d11(i, j, jw6Var, str);
        }
    }

    public static final void g(jw6 jw6Var, long j, String str, int i, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(1978666435);
        byte b2 = 4;
        int i4 = i2 | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128);
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                i3 = i;
                objT2 = new y77(i3, e4aVar, (ja3) null);
                uu5Var.t0(objT2);
            } else {
                i3 = i;
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            wr4 wr4VarF = qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2);
            tji tjiVarO0 = ayc.o0(300, 0, null, 6);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new et6((byte) 12);
                uu5Var.t0(objT3);
            }
            ul8.d(zBooleanValue, null, wr4VarF.a(new wr4(new lr4((d35) null, new fuf(tjiVarO0, new le2((gt5) objT3, b2)), (p32) null, (wnd) null, (nxi) null, (LinkedHashMap) null, 125))), null, null, ul8.N(-171972117, new v77(j, str, jw6Var, (byte) 0), uu5Var), uu5Var, 196608, 26);
        } else {
            i3 = i;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w77(jw6Var, j, str, i3, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    public static final void h(final ne6 ne6Var, final String str, final sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        f0d f0dVarW;
        ut5 ut5Var;
        String strB0;
        String strP;
        ne6Var.getClass();
        String str2 = ne6Var.p;
        uu5Var.k0(21490126);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(ne6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean zG = uu5Var.g(str2);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            w1 w1Var = null;
            if (str2 == null) {
                strB0 = null;
            } else {
                if (str2.length() == 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    strB0 = edg.B0(str2, "/t/p/w200/", "/t/p/w780/", false);
                } else {
                    strB0 = null;
                }
            }
            String str3 = (strB0 == null || ((Boolean) e4aVar.getValue()).booleanValue()) ? null : strB0;
            boolean z = str3 != null;
            byte b2 = 9;
            if (e77.i(ne6Var.d, "movie")) {
                w1Var = new w1(wh9.t, ne6Var.f, ne6Var.e, b2);
            } else if (!z) {
                w1Var = new w1(wh9.u, ne6Var.j, ne6Var.i, b2);
            }
            if (w1Var == null) {
                uu5Var.i0(262562431);
                uu5Var.r(false);
                strP = str3;
            } else {
                uu5Var.i0(262592532);
                strP = e77.P((wh9) w1Var.t, (Integer) w1Var.u, ne6Var.r, (String) w1Var.v, uu5Var, 0);
                uu5Var.r(false);
            }
            if (strP == null || strP.length() == 0) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b3 = 0;
                ut5Var = new ut5() { // from class: ye6
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        byte b4 = b3;
                        woi woiVar = woi.a;
                        int i4 = i;
                        sr9 sr9Var2 = sr9Var;
                        String str4 = str;
                        ne6 ne6Var2 = ne6Var;
                        uu5 uu5Var2 = (uu5) obj2;
                        ((Integer) obj3).getClass();
                        int i5 = i4 | 1;
                        switch (b4) {
                            case 0:
                                zr4.h(ne6Var2, str4, sr9Var2, uu5Var2, nal.K(i5));
                                break;
                            default:
                                zr4.h(ne6Var2, str4, sr9Var2, uu5Var2, nal.K(i5));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
                hv6Var.c = strP;
                kv6 kv6VarA = hv6Var.a();
                boolean zG2 = uu5Var.g(strP) | uu5Var.g(str3) | uu5Var.g(e4aVar);
                Object objT2 = uu5Var.T();
                if (zG2 || objT2 == obj) {
                    objT2 = new sm4(strP, str3, e4aVar, b2);
                    uu5Var.t0(objT2);
                }
                qgl.b(kv6VarA, str, sr9Var, null, (gt5) objT2, s73.a, uu5Var, i3 & 1008, 6, 31480);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b4 = 1;
            ut5Var = new ut5() { // from class: ye6
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    int i4 = i;
                    sr9 sr9Var2 = sr9Var;
                    String str4 = str;
                    ne6 ne6Var2 = ne6Var;
                    uu5 uu5Var2 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    int i5 = i4 | 1;
                    switch (b5) {
                        case 0:
                            zr4.h(ne6Var2, str4, sr9Var2, uu5Var2, nal.K(i5));
                            break;
                        default:
                            zr4.h(ne6Var2, str4, sr9Var2, uu5Var2, nal.K(i5));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(final ne6 ne6Var, final et5 et5Var, final et5 et5Var2, final wv0 wv0Var, v30 v30Var, boolean z, final sr9 sr9Var, final Boolean bool, final String str, uu5 uu5Var, final int i, final int i2) {
        int i3;
        et5 et5Var3;
        final v30 v30Var2;
        final boolean z2;
        sr9 sr9VarB;
        boolean z3;
        boolean z4;
        et5 et5Var4;
        et5 et5Var5;
        e00 e00Var;
        e00 e00Var2;
        za7 za7Var;
        boolean z5;
        float f;
        String strR;
        int i4;
        boolean z6;
        boolean z7;
        o37 o37VarE;
        uu5 uu5Var2 = uu5Var;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        ne6Var.getClass();
        et5Var.getClass();
        uu5Var2.k0(-1620281010);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.i(ne6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            et5Var3 = et5Var;
            i3 |= uu5Var2.i(et5Var3) ? 32 : 16;
        } else {
            et5Var3 = et5Var;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.i(et5Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var2.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var2.e(v30Var.ordinal()) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 |= 196608;
        } else if ((196608 & i) == 0) {
            i3 |= uu5Var2.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var2.g(bool) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= uu5Var2.g(str) ? 67108864 : 33554432;
        }
        if (uu5Var2.Y(i3 & 1, (38347923 & i3) != 38347922)) {
            boolean z8 = i5 != 0 ? true : z;
            boolean z9 = e77.i(ne6Var.d, "movie") || ne6Var.a();
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            boolean z10 = bool != null && str == null;
            float f2 = (bool == null || z10) ? 1.0f : 0.38f;
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            if (bool == null) {
                uu5Var2.i0(1983110998);
                uu5Var2.r(false);
                sr9VarB = pr9Var;
            } else if (str != null) {
                uu5Var2.i0(1983116577);
                boolean z11 = (234881024 & i3) == 67108864;
                Object objT = uu5Var2.T();
                if (z11 || objT == jy1Var) {
                    z3 = false;
                    objT = new bf6(str, 0 == true ? 1 : 0);
                    uu5Var2.t0(objT);
                } else {
                    z3 = false;
                }
                sr9VarB = a8e.b(pr9Var, z3, (gt5) objT);
                uu5Var2.r(z3);
            } else {
                uu5Var2.i0(1983119431);
                boolean z12 = (29360128 & i3) == 8388608;
                Object objT2 = uu5Var2.T();
                if (z12 || objT2 == jy1Var) {
                    objT2 = new or4(bool, (byte) 14);
                    uu5Var2.t0(objT2);
                }
                sr9VarB = a8e.b(pr9Var, false, (gt5) objT2);
                uu5Var2.r(false);
            }
            sr9 sr9VarK = sr9VarF.K(sr9VarB);
            String strJ = null;
            hgd hgdVar = z10 ? new hgd(1) : null;
            if (bool == null || z10) {
                z4 = false;
                uu5Var2.i0(1983131029);
                uu5Var2.r(false);
                et5Var4 = et5Var3;
            } else {
                uu5Var2.i0(1347533490);
                Object objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    objT3 = new rm5((byte) 12);
                    uu5Var2.t0(objT3);
                }
                z4 = false;
                uu5Var2.r(false);
                et5Var4 = (et5) objT3;
            }
            if (et5Var2 == null) {
                uu5Var2.i0(1347587150);
                uu5Var2.r(z4);
                et5Var5 = null;
            } else {
                uu5Var2.i0(1347587151);
                boolean zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var2);
                Object objT4 = uu5Var2.T();
                if (zI || objT4 == jy1Var) {
                    objT4 = new vg0(l76Var, et5Var2, (byte) 8);
                    uu5Var2.t0(objT4);
                }
                uu5Var2.r(false);
                et5Var5 = (et5) objT4;
            }
            sr9 sr9VarG0 = leg.G0(ayc.s(sr9VarK, false, null, hgdVar, null, et5Var5, et5Var4, 235), 16.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
            boolean z13 = z10;
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            za7 za7Var2 = ci7.l0;
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var3 = akd.y;
            tl8.P(e00Var3, uu5Var2, xhdVarA);
            e00 e00Var4 = akd.x;
            tl8.P(e00Var4, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var5 = akd.z;
            tl8.P(e00Var5, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var6 = akd.w;
            tl8.P(e00Var6, uu5Var2, sr9VarF0);
            if (bool != null) {
                uu5Var2.i0(724422723);
                za7Var = za7Var2;
                e00Var = e00Var6;
                e00Var2 = e00Var5;
                z5 = true;
                f = 1.0f;
                hz1.d(bool.booleanValue() && z13, null, z13, null, uu5Var2, 48, 52);
                uu5Var2.r(false);
            } else {
                e00Var = e00Var6;
                e00Var2 = e00Var5;
                za7Var = za7Var2;
                z5 = true;
                f = 1.0f;
                uu5Var2.i0(724596664);
                uu5Var2.r(false);
            }
            float f3 = f2;
            l(ne6Var, h8e.k(ttf.t(pr9Var, 120.0f), f3), uu5Var2, i3 & 14);
            xj7 xj7Var = new xj7(f, z5);
            ee0 ee0Var = new ee0(4.0f, z5, new ds());
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(ee0Var, pg1Var, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var3, uu5Var2, bo2VarA);
            tl8.P(e00Var4, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF1);
            sr9 sr9VarK2 = h8e.k(pr9Var, f3);
            bo2 bo2VarA2 = zn2.a(new ee0(4.0f, true, new ds()), pg1Var, uu5Var2, 6);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarK2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var3, uu5Var2, bo2VarA2);
            tl8.P(e00Var4, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
            tl8.P(e00Var, uu5Var2, sr9VarF2);
            String strD0 = ual.d0(R.string.unknown_title, uu5Var2);
            strD0.getClass();
            if (e77.i(ne6Var.d, "movie")) {
                strR = ne6Var.g;
                if (strR == null) {
                    strR = "";
                }
                v30Var2 = v30Var;
            } else {
                String str2 = ne6Var.k;
                if (str2 != null) {
                    strD0 = str2;
                }
                v30Var2 = v30Var;
                strR = q6e.R(v30Var2, strD0, ne6Var.l);
            }
            r4h.b(strR, null, akd.n(uu5Var2).q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).k, uu5Var, 1572864, 24960, 110522);
            uu5Var2 = uu5Var;
            if (z9) {
                uu5Var2.i0(-904567347);
                i4 = i3;
                o(ne6Var.h, ne6Var.o, ne6Var.s, wv0Var, uu5Var2, i4 & 7168);
                uu5Var2.r(false);
            } else {
                i4 = i3;
                uu5Var2.i0(-904261563);
                Integer num = ne6Var.m;
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = ne6Var.n;
                StringBuilder sb = new StringBuilder(lt4.x(iIntValue, num2 != null ? num2.intValue() : 0));
                String str3 = ne6Var.g;
                if (str3 != null) {
                    sb.append(" · ");
                    sb.append(str3);
                }
                r4h.b(sb.toString(), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            if (z9) {
                uu5Var2.i0(-903887641);
                String str4 = ne6Var.b;
                str4.getClass();
                gu3 gu3Var = gu3.a;
                if (!gu3.s(str4) && !gu3.p(str4) && (o37VarE = gu3.E(str4)) != null) {
                    strJ = gu3.j(o37VarE, gu3.c ? "HH:mm" : gu3.u("h:mm a", "hmm"));
                }
                String str5 = strJ;
                if (!z8 || str5 == null) {
                    z7 = false;
                    uu5Var2.i0(-903447100);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-903709174);
                    r4h.b(str5, null, wl2.c(0.7f, akd.n(uu5Var2).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    z7 = false;
                    uu5Var2.r(false);
                }
                uu5Var2.r(z7);
                z6 = z8;
            } else {
                uu5Var2.i0(-903412597);
                uu5 uu5Var3 = uu5Var2;
                boolean z14 = z8;
                d(ne6Var.o, ne6Var.s, ne6Var.b, wv0Var, z14, uu5Var3, (i4 & 7168) | ((i4 >> 3) & 57344));
                z6 = z14;
                uu5Var2 = uu5Var3;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            if (bool == null || str == null) {
                uu5Var2.i0(-1178693298);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1178905152);
                r4h.b(str, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, (i4 >> 24) & 14, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
            z2 = z6;
        } else {
            v30Var2 = v30Var;
            uu5Var2.b0();
            z2 = z;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: cf6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zr4.i(ne6Var, et5Var, et5Var2, wv0Var, v30Var2, z2, sr9Var, bool, str, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void j(mui muiVar, et5 et5Var, et5 et5Var2, wv0 wv0Var, v30 v30Var, boolean z, sr9 sr9Var, Boolean bool, String str, uu5 uu5Var, int i) {
        int i2;
        boolean z2;
        et5Var.getClass();
        uu5Var.k0(-1207461925);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(muiVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.e(v30Var.ordinal()) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var.g(bool) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= uu5Var.g(str) ? 67108864 : 33554432;
        }
        if (uu5Var.Y(i3 & 1, (38347923 & i3) != 38347922)) {
            i(as4.c0(muiVar), et5Var, et5Var2, wv0Var, v30Var, true, sr9Var, bool, str, uu5Var, i3 & 268435440, 0);
            z2 = true;
        } else {
            uu5Var.b0();
            z2 = z;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new df6(muiVar, et5Var, et5Var2, wv0Var, v30Var, z2, sr9Var, bool, str, i);
        }
    }

    public static final void k(ne6 ne6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2 = sr9Var;
        uu5 uu5Var2 = uu5Var;
        ne6Var.getClass();
        Integer num = ne6Var.n;
        Integer num2 = ne6Var.m;
        String str = ne6Var.i;
        uu5Var2.k0(-1450068512);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.i(ne6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(sr9Var2) ? 32 : 16;
        }
        if (!uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2.b0();
        } else if (e77.i(ne6Var.d, "movie")) {
            uu5Var2.i0(-209856457);
            r9g.d(ne6Var.e, true, sr9Var2, null, true, uu5Var2, ((i2 << 3) & 896) | 24624, 8);
            uu5Var2.r(false);
            sr9Var2 = sr9Var;
        } else if (ne6Var.a()) {
            uu5Var2.i0(-209719158);
            sr9Var2 = sr9Var;
            r9g.d(str == null ? "" : str, false, sr9Var2, null, true, uu5Var2, ((i2 << 3) & 896) | 24624, 8);
            uu5Var2.r(false);
        } else {
            uu5Var2.i0(-209481171);
            of9 of9Var = (of9) uu5Var2.k(pf9.a);
            String strJ0 = qgl.j0(num2 != null ? num2.intValue() : 0, num != null ? num.intValue() : 0, str == null ? "" : str);
            if (str == null) {
                str = "";
            }
            int iIntValue = num2 != null ? num2.intValue() : 0;
            int iIntValue2 = num != null ? num.intValue() : 0;
            of9Var.getClass();
            Double d2 = (Double) of9Var.t.get(qgl.j0(iIntValue, iIntValue2, str));
            Double d3 = null;
            if (d2 == null || d2.doubleValue() <= 0.0d) {
                d2 = null;
            }
            boolean zContainsKey = of9Var.m.containsKey(strJ0);
            boolean z = of9Var.l.containsKey(ne6Var.e) || of9Var.n.containsKey(strJ0);
            Integer numValueOf = d2 != null ? Integer.valueOf(ul8.Q(d2.doubleValue())) : null;
            if (d2 != null && d2.doubleValue() % 1.0d != 0.0d) {
                d3 = d2;
            }
            sr9Var2 = sr9Var;
            r9g.c(jsh.q, false, sr9Var2, false, zContainsKey, z, false, numValueOf, d3, null, uu5Var, ((i2 << 3) & 896) | 54, 584);
            uu5Var2 = uu5Var;
            uu5Var2.r(false);
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new af6(ne6Var, sr9Var2, i, (byte) 1);
        }
    }

    public static final void l(ne6 ne6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-1861689343);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(ne6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9 sr9VarF = d26.f(1.7777778f, sr9Var, false);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            gjg.a(ttf.d(pr9Var, 1.0f), new z3g(8.0f, 8.0f, 8.0f, 8.0f), ((pl8) uu5Var.k(sl8.a)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(-279723456, new ze6(ne6Var), uu5Var), uu5Var, 12582918, 120);
            k(ne6Var, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), uu5Var, i3 & 14);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new af6(ne6Var, sr9Var, i, (byte) 0);
        }
    }

    public static final void m(int i, uu5 uu5Var) {
        uu5Var.k0(1257244356);
        if (i == 0 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = nt6.z;
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) ((fu5) objT);
            uu5Var.j0(-1115894518);
            uu5Var.j0(1886828752);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            if (uu5Var.T) {
                uu5Var.l(new eg2(et5Var, (byte) 2));
            } else {
                uu5Var.w0();
            }
            lra.x(uu5Var, true, false, false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qj3(i, (byte) 16);
        }
    }

    public static final void n(epa epaVar, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        int i2;
        long jC;
        dl6 dl6Var = qt.e;
        epaVar.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1510260690);
        int i3 = i | (uu5Var.i(epaVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new rm5((byte) 21);
                uu5Var.t0(objT);
            }
            qx3 qx3VarB = w2b.b(0, (et5) objT, uu5Var, 384, 3);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = gzf.a(new z34(qx3VarB, (byte) 5));
                uu5Var.t0(objT3);
            }
            d5g d5gVar = (d5g) objT3;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.n, dl6Var);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            dl6 dl6Var2 = dl6Var;
            e77.d(qx3VarB, ttf.d(pr9Var, 1.0f), null, null, 0, 0.0f, null, null, false, null, null, null, null, null, ul8.N(1467100040, new vb((Object) epaVar, (Object) gt5Var, (Object) et5Var, (byte) 7), uu5Var), uu5Var, 48, 196608, 32764);
            rg1 rg1Var = xe8.w;
            yn1 yn1Var = yn1.a;
            uu5Var2 = uu5Var;
            rpe.y(et5Var, leg.J0(yn1Var.a(pr9Var, rg1Var), 0.0f, 48.0f, 8.0f, 0.0f, 9), false, null, null, null, d77.E, uu5Var2, ((i3 >> 3) & 14) | 805306368, 508);
            pg1 pg1Var = xe8.H;
            sr9 sr9VarJ0 = leg.J0(ttf.f(yn1Var.a(pr9Var, xe8.B), 1.0f), 24.0f, 0.0f, 24.0f, 48.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            pp6 pp6Var = jn4.e;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(pp6Var, xe8.D, uu5Var2, 6);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            uu5Var2.i0(-1322910098);
            int i4 = 0;
            while (i4 < 3) {
                boolean z2 = ((c4b) qx3VarB.e.u).h() == i4;
                sr9 sr9VarG = dtk.g(ttf.p(leg.H0(pr9Var, 4.0f, 0.0f, 2), z2 ? 10.0f : 8.0f), khd.a);
                if (z2) {
                    uu5Var2.i0(2074797211);
                    jC = ((pl8) uu5Var2.k(sl8.a)).a.a;
                    i2 = 0;
                    uu5Var2.r(false);
                } else {
                    i2 = 0;
                    uu5Var2.i0(2074908191);
                    jC = wl2.c(0.3f, ((pl8) uu5Var2.k(sl8.a)).a.s);
                    uu5Var2.r(false);
                }
                dl6 dl6Var3 = dl6Var2;
                tn1.a(i2, uu5Var2, v76.w(sr9VarG, jC, dl6Var3));
                i4++;
                dl6Var2 = dl6Var3;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
            if (((Boolean) d5gVar.getValue()).booleanValue()) {
                uu5Var2.i0(760467824);
                uu5Var2.r(false);
            } else {
                bvc.p(24.0f, 759116658, uu5Var2, uu5Var2, pr9Var);
                boolean zI = uu5Var2.i(hc3Var) | uu5Var2.g(qx3VarB);
                Object objT4 = uu5Var2.T();
                if (zI || objT4 == jy1Var) {
                    objT4 = new ik5(hc3Var, qx3VarB, (byte) 13);
                    uu5Var2.t0(objT4);
                }
                sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 56.0f);
                z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
                s1b s1bVar = qr1.a;
                rpe.j((et5) objT4, sr9VarH, false, z3gVar, qr1.b(((pl8) uu5Var2.k(sl8.a)).a.a, 0L, 0L, 0L, uu5Var, 14), null, null, null, null, ul8.N(643923207, new t6((Object) qx3VarB, (byte) 17), uu5Var), uu5Var, 805306416, 484);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(epaVar, et5Var, gt5Var, false, i, (byte) 19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public static final void o(Integer num, Integer num2, Double d2, wv0 wv0Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        ?? r1;
        pr9 pr9Var;
        uu5 uu5Var3;
        uu5 uu5Var4;
        uu5 uu5Var5;
        uu5 uu5Var6 = uu5Var;
        uu5Var6.k0(964076691);
        if ((i & 6) == 0) {
            i2 = (uu5Var6.g(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var6.g(num2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var6.g(d2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var6.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 2048 : 1024;
        }
        if (uu5Var6.Y(i2 & 1, (i2 & 1171) != 1170)) {
            fw0 fw0VarO = e77.O(wv0Var);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var6, 54);
            int iHashCode = Long.hashCode(uu5Var6.U);
            scb scbVarM = uu5Var6.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var6, pr9Var2);
            u03.d.getClass();
            uu5Var6.m0();
            if (uu5Var6.T) {
                uu5Var6.l(ci7.l0);
            } else {
                uu5Var6.w0();
            }
            tl8.P(akd.y, uu5Var6, xhdVarA);
            tl8.P(akd.x, uu5Var6, scbVarM);
            tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode));
            tl8.K(uu5Var6);
            tl8.P(akd.w, uu5Var6, sr9VarF0);
            uu5Var6.i0(1851026744);
            StringBuilder sb = new StringBuilder();
            if (num != null) {
                sb.append(num.intValue());
            }
            if (num2 == null) {
                uu5Var6.i0(-1179739772);
                uu5Var6.r(false);
            } else {
                uu5Var6.i0(-1179739771);
                int iIntValue = num2.intValue();
                if (sb.length() > 0) {
                    sb.append(" · ");
                }
                sb.append(lyb.t(iIntValue, 2, 0, uu5Var6, true));
                uu5Var6.r(false);
            }
            String string = sb.toString();
            uu5Var6.r(false);
            if (string.length() > 0) {
                uu5Var6.i0(1547525623);
                egc egcVar = sl8.a;
                t5h t5hVar = ((pl8) uu5Var6.k(egcVar)).b.o;
                long j = ((pl8) uu5Var6.k(egcVar)).a.s;
                pr9Var = pr9Var2;
                r1 = 0;
                r4h.b(string, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
                uu5 uu5Var7 = uu5Var;
                uu5Var7.r(false);
                uu5Var3 = uu5Var7;
            } else {
                r1 = 0;
                pr9Var = pr9Var2;
                uu5Var6.i0(1547708523);
                uu5Var6.r(false);
                uu5Var3 = uu5Var6;
            }
            if (d2 == null) {
                uu5Var3.i0(1547756944);
                uu5Var3.r(r1);
                uu5Var5 = uu5Var3;
            } else {
                uu5Var3.i0(1547756945);
                double dDoubleValue = d2.doubleValue();
                if (string.length() > 0) {
                    uu5Var3.i0(-1533730134);
                    zk4 zk4Var = sl8.a;
                    r4h.b("·", null, ((pl8) uu5Var3.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.o, uu5Var, 6, 0, 131066);
                    uu5 uu5Var8 = uu5Var;
                    uu5Var8.r(r1);
                    uu5Var4 = uu5Var8;
                } else {
                    uu5Var3.i0(-1533532695);
                    uu5Var3.r(r1);
                    uu5Var4 = uu5Var3;
                }
                rs6.b(ck7.O(fw0VarO.a, r1, uu5Var4), ual.d0(fw0VarO.b, uu5Var4), ttf.p(pr9Var, 12.0f), e77.G(fw0VarO, uu5Var4), uu5Var4, 392);
                String str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                egc egcVar2 = sl8.a;
                r4h.b(str, null, ((pl8) uu5Var4.k(egcVar2)).a.s, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(egcVar2)).b.o, uu5Var, 1572864, 0, 131002);
                uu5 uu5Var9 = uu5Var;
                uu5Var9.r(r1);
                uu5Var5 = uu5Var9;
            }
            uu5Var5.r(true);
            uu5Var2 = uu5Var5;
        } else {
            uu5Var6.b0();
            uu5Var2 = uu5Var6;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((byte) 9, i, (Object) num, (Object) num2, (Object) d2, (Object) wv0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(final w35 w35Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        int iIntValue;
        jsh jshVar;
        w35Var.getClass();
        uu5Var.k0(-1424845359);
        final byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(w35Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        Object[] objArr = 0;
        final byte b3 = 1;
        final byte b4 = 3;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            of9 of9Var = (of9) uu5Var.k(pf9.a);
            Object[] objArr2 = w35Var.c == wh9.w;
            String str = w35Var.p;
            if (str == null) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final Object[] objArr3 = objArr == true ? 1 : 0;
                    f0dVarW.d = new ut5() { // from class: b55
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = objArr3;
                            woi woiVar = woi.a;
                            int i3 = i;
                            sr9 sr9Var2 = sr9Var;
                            w35 w35Var2 = w35Var;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            int i4 = i3 | 1;
                            switch (b5) {
                                case 0:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                                case 1:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                                case 2:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                                default:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            Integer num = w35Var.q;
            if (num == null) {
                f0d f0dVarW2 = uu5Var.w();
                if (f0dVarW2 != null) {
                    f0dVarW2.d = new ut5() { // from class: b55
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b5 = b3;
                            woi woiVar = woi.a;
                            int i3 = i;
                            sr9 sr9Var2 = sr9Var;
                            w35 w35Var2 = w35Var;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            int i4 = i3 | 1;
                            switch (b5) {
                                case 0:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                                case 1:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                                case 2:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                                default:
                                    zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            int iIntValue2 = num.intValue();
            if (objArr2 == true) {
                Integer num2 = w35Var.r;
                if (num2 == null) {
                    f0d f0dVarW3 = uu5Var.w();
                    if (f0dVarW3 != null) {
                        f0dVarW3.d = new ut5() { // from class: b55
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                byte b5 = b2;
                                woi woiVar = woi.a;
                                int i3 = i;
                                sr9 sr9Var2 = sr9Var;
                                w35 w35Var2 = w35Var;
                                uu5 uu5Var2 = (uu5) obj;
                                ((Integer) obj2).getClass();
                                int i4 = i3 | 1;
                                switch (b5) {
                                    case 0:
                                        zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                        break;
                                    case 1:
                                        zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                        break;
                                    case 2:
                                        zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                        break;
                                    default:
                                        zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i4));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        return;
                    }
                    return;
                }
                iIntValue = num2.intValue();
            } else {
                iIntValue = -1;
            }
            String strJ0 = qgl.j0(iIntValue2, iIntValue, str);
            mzf mzfVar = objArr2 != false ? of9Var.l : of9Var.k;
            if (w35Var.s) {
                jshVar = jsh.v;
            } else if (w35Var.t) {
                jshVar = jsh.u;
            } else {
                jshVar = w35Var.u ? jsh.t : jsh.q;
            }
            int i3 = i2;
            r9g.c(jshVar, false, sr9Var, true, of9Var.m.containsKey(strJ0), mzfVar.containsKey(w35Var.a) || of9Var.n.containsKey(strJ0), false, w35Var.v, w35Var.w, null, uu5Var, ((i3 << 3) & 896) | 3120, 576);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW4 = uu5Var.w();
        if (f0dVarW4 != null) {
            f0dVarW4.d = new ut5() { // from class: b55
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    int i4 = i;
                    sr9 sr9Var2 = sr9Var;
                    w35 w35Var2 = w35Var;
                    uu5 uu5Var2 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    int i5 = i4 | 1;
                    switch (b5) {
                        case 0:
                            zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i5));
                            break;
                        case 1:
                            zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i5));
                            break;
                        case 2:
                            zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i5));
                            break;
                        default:
                            zr4.p(w35Var2, sr9Var2, uu5Var2, nal.K(i5));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void q(String str, ArrayList arrayList, int i, gt5 gt5Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-1978032005);
        int i3 = i2 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(arrayList) ? 32 : 16) | (uu5Var2.e(i) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024);
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 8.0f, 1);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            r4h.b(str, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.i, uu5Var, (i3 & 14) | 1572912, 0, 131004);
            uu5Var2 = uu5Var;
            dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(-1911983424, new cv4((byte) 2, i, gt5Var, arrayList), uu5Var2), uu5Var2, 1573296, 57);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) str, (Serializable) arrayList, i, (Object) gt5Var, i2, (byte) 12);
        }
    }

    public static final void r(final jw6 jw6Var, final long j, final String str, final String str2, float f, int i, uu5 uu5Var, final int i2) {
        float f2;
        int i3;
        uu5Var.k0(1934912237);
        int i4 = i2 | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.g(str2) ? 2048 : 1024);
        if (uu5Var.Y(i4 & 1, (74899 & i4) != 74898)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = bf3.a(0.92f);
                uu5Var.t0(objT);
            }
            yz yzVar = (yz) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = bf3.a(0.0f);
                uu5Var.t0(objT2);
            }
            yz yzVar2 = (yz) objT2;
            boolean zI = uu5Var.i(yzVar2) | uu5Var.i(yzVar);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                i3 = i;
                objT3 = new z77(i3, yzVar, yzVar2, null);
                uu5Var.t0(objT3);
            } else {
                i3 = i;
            }
            jn4.h((ut5) objT3, uu5Var, woi.a);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            float fFloatValue = ((Number) yzVar.d()).floatValue();
            sr9 sr9VarK = h8e.k(q7b.i0(sr9VarF, fFloatValue, fFloatValue), ((Number) yzVar2.d()).floatValue());
            z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            egc egcVar = sl8.a;
            f2 = f;
            long jC = wl2.c(f2, ((pl8) uu5Var.k(egcVar)).a.r);
            long jB = dn2.b(jC, uu5Var);
            long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
            long jC2 = wl2.c(0.38f, jB);
            cn2 cn2Var = ((pl8) uu5Var.k(egcVar)).a;
            xy1 xy1Var = cn2Var.a0;
            if (xy1Var == null) {
                xy1Var = new xy1(dn2.d(cn2Var, 38), dn2.a(cn2Var, dn2.d(cn2Var, 38)), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 43)), dn2.d(cn2Var, 38)), wl2.c(0.38f, dn2.a(cn2Var, dn2.d(cn2Var, 38))));
                cn2Var.a0 = xy1Var;
            }
            hz1.a(sr9VarK, z3gVar, new xy1(jC != 16 ? jC : xy1Var.a, jB != 16 ? jB : xy1Var.b, jE != 16 ? jE : xy1Var.c, jC2 != 16 ? jC2 : xy1Var.d), null, ul8.N(-1600688801, new o17((byte) 1, j, jw6Var, str, str2), uu5Var), uu5Var, 196608);
        } else {
            f2 = f;
            i3 = i;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final int i5 = i3;
            final float f3 = f2;
            f0dVarW.d = new ut5(j, str, str2, f3, i5, i2) { // from class: t77
                public final /* synthetic */ long t;
                public final /* synthetic */ String u;
                public final /* synthetic */ String v;
                public final /* synthetic */ float w;
                public final /* synthetic */ short x;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(221185);
                    zr4.r(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void s(List list, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1366231869);
        int i2 = i | (uu5Var2.g(list) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = bf3.a(0.8f);
                uu5Var2.t0(objT);
            }
            yz yzVar = (yz) objT;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = bf3.a(0.0f);
                uu5Var2.t0(objT2);
            }
            yz yzVar2 = (yz) objT2;
            boolean zI = uu5Var2.i(yzVar) | uu5Var2.i(yzVar2);
            Object objT3 = uu5Var2.T();
            if (zI || objT3 == jy1Var) {
                objT3 = new iw1((byte) 10, (ja3) null, (Object) yzVar, (Object) yzVar2);
                uu5Var2.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var2, woi.a);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            pg1 pg1Var = xe8.H;
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            ayc.k(uu5Var2, ttf.h(pr9Var, 96.0f));
            if (list.isEmpty()) {
                uu5Var2.i0(585648543);
                ee0 ee0Var = new ee0(32.0f, true, new ds());
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                sr9 sr9VarX = ttf.x(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 2);
                bo2 bo2VarA2 = zn2.a(ee0Var, pg1Var, uu5Var2, 54);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarX);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, bo2VarA2);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                f(k2a.F(), -219507188563968L, ual.d0(R.string.intro_bullet_track, uu5Var2), uu5Var2, 0);
                jw6 jw6VarW = z6e.W();
                float f = r9g.a;
                f(jw6VarW, -93458488360960L, ual.d0(R.string.intro_bullet_rate, uu5Var2), uu5Var2, 0);
                jw6 jw6VarB = p7b.g;
                if (jw6VarB == null) {
                    iw6 iw6Var = new iw6("Rounded.Search", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVar = new q6b();
                    q6bVar.j(15.5f, 14.0f);
                    q6bVar.g(-0.79f);
                    q6bVar.i(-0.28f, -0.27f);
                    q6bVar.e(1.2f, -1.4f, 1.82f, -3.31f, 1.48f, -5.34f);
                    q6bVar.e(-0.47f, -2.78f, -2.79f, -5.0f, -5.59f, -5.34f);
                    q6bVar.e(-4.23f, -0.52f, -7.79f, 3.04f, -7.27f, 7.27f);
                    q6bVar.e(0.34f, 2.8f, 2.56f, 5.12f, 5.34f, 5.59f);
                    q6bVar.e(2.03f, 0.34f, 3.94f, -0.28f, 5.34f, -1.48f);
                    q6bVar.i(0.27f, 0.28f);
                    q6bVar.o(0.79f);
                    q6bVar.i(4.25f, 4.25f);
                    q6bVar.e(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0.0f);
                    q6bVar.e(0.41f, -0.41f, 0.41f, -1.08f, 0.0f, -1.49f);
                    tb2.y(q6bVar, 15.5f, 14.0f, 9.5f, 14.0f);
                    q6bVar.d(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
                    q6bVar.l(7.01f, 5.0f, 9.5f, 5.0f);
                    q6bVar.l(14.0f, 7.01f, 14.0f, 9.5f);
                    q6bVar.l(11.99f, 14.0f, 9.5f, 14.0f);
                    q6bVar.c();
                    iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    p7b.g = jw6VarB;
                }
                f(jw6VarB, ((pl8) uu5Var2.k(sl8.a)).a.a, ual.d0(R.string.intro_bullet_discover, uu5Var2), uu5Var2, 0);
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(584089305);
                Object objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    k3b k3bVar = new k3b(0, jk8.S(new k3b(1, d77.G), new k3b(3, d77.I)));
                    k3b k3bVar2 = new k3b(1, jk8.S(new k3b(49, d77.K), new k3b(51, d77.M)));
                    Map mapSingletonMap = Collections.singletonMap(2, d77.O);
                    mapSingletonMap.getClass();
                    objT4 = jk8.S(k3bVar, k3bVar2, new k3b(2, mapSingletonMap));
                    uu5Var2.t0(objT4);
                }
                Map map = (Map) objT4;
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                ck7.n(list, sr9VarF.K(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), map, uu5Var2, i2 & 14);
                uu5Var2.r(false);
            }
            String strL = fk2.l(24.0f, R.string.intro_welcome_title, uu5Var2, uu5Var2, pr9Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strL, leg.H0(h8e.k(pr9Var, ((Number) yzVar2.d()).floatValue()), 24.0f, 0.0f, 2), ((pl8) uu5Var2.k(zk4Var)).a.o, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.d, uu5Var, 1572864, 0, 129976);
            r4h.b(fk2.l(8.0f, R.string.intro_welcome_subtitle, uu5Var, uu5Var, pr9Var), leg.H0(h8e.k(pr9Var, ((Number) yzVar2.d()).floatValue()), 24.0f, 0.0f, 2), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, 0, 0, 130040);
            ayc.k(uu5Var, ttf.h(pr9Var, 20.0f));
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            sr9 sr9VarH0 = leg.H0(pr9Var, 32.0f, 0.0f, 2);
            bo2 bo2VarA3 = zn2.a(ee0Var2, xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA3);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            jw6 jw6VarA = ul8.A();
            float f2 = r9g.a;
            g(jw6VarA, -56138606992949248L, ual.d0(R.string.intro_bullet_track, uu5Var), 0, uu5Var, 3072);
            g(z6e.W(), -93458488360960L, ual.d0(R.string.intro_bullet_rate, uu5Var), 150, uu5Var, 3072);
            g(sqh.s(), -219507188563968L, ual.d0(R.string.intro_bullet_discover, uu5Var), 300, uu5Var, 3072);
            uu5Var2 = uu5Var;
            b3.t(uu5Var2, true, pr9Var, 160.0f, uu5Var2);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x77(list, i, (byte) 0);
        }
    }

    public static final void t(StringBuilder sb, Class cls) {
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            sb.append("V");
            return;
        }
        if (cls.equals(Integer.TYPE)) {
            sb.append("I");
            return;
        }
        if (cls.equals(Long.TYPE)) {
            sb.append("J");
            return;
        }
        if (cls.equals(Short.TYPE)) {
            sb.append("S");
            return;
        }
        if (cls.equals(Byte.TYPE)) {
            sb.append("B");
            return;
        }
        if (cls.equals(Boolean.TYPE)) {
            sb.append("Z");
            return;
        }
        if (cls.equals(Character.TYPE)) {
            sb.append("C");
            return;
        }
        if (cls.equals(Float.TYPE)) {
            sb.append("F");
            return;
        }
        if (cls.equals(Double.TYPE)) {
            sb.append("D");
            return;
        }
        sb.append("L");
        String strReplace = cls.getName().replace('.', '/');
        strReplace.getClass();
        sb.append((CharSequence) strReplace);
        sb.append(";");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[LOOP:0: B:22:0x0066->B:25:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[EDGE_INSN: B:30:0x004e->B:18:0x004e BREAK  A[LOOP:0: B:22:0x0066->B:25:0x0072], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:21:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object u(defpackage.ujg r7, defpackage.cmb r8, defpackage.bd1 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.uo5
            if (r0 == 0) goto L13
            r0 = r9
            uo5 r0 = (defpackage.uo5) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            uo5 r0 = new uo5
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.y
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            cmb r7 = r0.w
            ujg r8 = r0.v
            defpackage.d26.N(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L5d
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L34:
            defpackage.d26.N(r9)
            vjg r9 = r7.w
            bmb r9 = r9.L
            java.util.List r9 = r9.a
            int r1 = r9.size()
            r4 = r2
        L42:
            if (r4 >= r1) goto L78
            java.lang.Object r5 = r9.get(r4)
            jmb r5 = (defpackage.jmb) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L75
        L4e:
            r0.v = r7
            r0.w = r8
            r0.y = r3
            java.lang.Object r9 = r7.d(r8, r0)
            jc3 r1 = defpackage.jc3.q
            if (r9 != r1) goto L5d
            return r1
        L5d:
            bmb r9 = (defpackage.bmb) r9
            java.util.List r9 = r9.a
            int r1 = r9.size()
            r4 = r2
        L66:
            if (r4 >= r1) goto L78
            java.lang.Object r5 = r9.get(r4)
            jmb r5 = (defpackage.jmb) r5
            boolean r5 = r5.d
            if (r5 != 0) goto L4e
            int r4 = r4 + 1
            goto L66
        L75:
            int r4 = r4 + 1
            goto L42
        L78:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr4.u(ujg, cmb, bd1):java.lang.Object");
    }

    public static final Object v(omb ombVar, ut5 ut5Var, ja3 ja3Var) {
        vjg vjgVar = (vjg) ombVar;
        Object objT1 = vjgVar.t1(ja3Var, new xm1((byte) 1, null, ja3Var.s(), ut5Var));
        return objT1 == jc3.q ? objT1 : woi.a;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public static final defpackage.yr4 w(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r17v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public static final ly1 x(ba5 ba5Var, vah vahVar) {
        Object next;
        Object next2;
        o37 o37Var;
        o37 o37Var2;
        o37 o37VarA0;
        o37 o37VarA1;
        ws4 ws4Var = v85.v;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((v85) next).q.equalsIgnoreCase(ba5Var.j));
        v85 v85Var = (v85) next;
        ws4 ws4Var2 = m95.w;
        g2 g2VarE2 = tb2.e(ws4Var2, ws4Var2);
        do {
            if (!g2VarE2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = g2VarE2.next();
        } while (!edg.x0(((m95) next2).name(), ba5Var.k, true));
        m95 m95Var = (m95) next2;
        String lowerCase = ba5Var.e.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!lowerCase.equals("local")) {
            vahVar = lowerCase.equals("utc") ? vah.b : null;
        }
        if (vahVar != null) {
            try {
                o37VarA0 = rn3.a0(ma8.a(oa8.Companion, ba5Var.c), vahVar);
            } catch (IllegalArgumentException unused) {
                o37VarA0 = null;
            }
            try {
                o37VarA1 = rn3.a0(ma8.a(oa8.Companion, ba5Var.d), vahVar);
            } catch (IllegalArgumentException unused2) {
                o37VarA1 = null;
            }
            o37Var2 = o37VarA1;
            o37Var = o37VarA0;
        } else {
            o37Var = null;
            o37Var2 = null;
        }
        if (xcg.X0(ba5Var.a) || !ba5Var.h || v85Var == null || m95Var == null || o37Var == null || o37Var2 == null || o37Var.compareTo(o37Var2) >= 0) {
            return null;
        }
        return new ly1(ba5Var, o37Var, o37Var2, v85Var, m95Var);
    }

    public static final boolean y(vz6 vz6Var) {
        return !vz6Var.h && vz6Var.d;
    }

    public static final e4a z(u57 u57Var, uu5 uu5Var, int i) {
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(Boolean.FALSE);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        byte b2 = 1;
        boolean z = (((i & 14) ^ 6) > 4 && uu5Var.g(u57Var)) || (i & 6) == 4;
        Object objT2 = uu5Var.T();
        if (z || objT2 == jy1Var) {
            objT2 = new lf4(u57Var, e4aVar, null, b2);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, u57Var);
        return e4aVar;
    }
}
