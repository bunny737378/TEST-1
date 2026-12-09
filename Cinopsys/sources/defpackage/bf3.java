package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import com.cinopsys.movieshows.R;
import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.LockSupport;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class bf3 {
    public static final f30 a = new f30(Float.POSITIVE_INFINITY);
    public static final g30 b = new g30(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final h30 c = new h30(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final i30 d = new i30(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final f30 e = new f30(Float.NEGATIVE_INFINITY);
    public static final g30 f = new g30(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final h30 g = new h30(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final i30 h = new i30(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final uoa i = new uoa(5);
    public static final xw j = new xw(8);
    public static final evg k = new evg(7);

    public static final String A(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final String C(nli nliVar) {
        StringBuilder sb = new StringBuilder(F(nliVar));
        sb.append(nliVar.a);
        int i2 = nliVar.c;
        if (i2 != 0 && i2 != nliVar.d().t) {
            sb.append(":");
            sb.append(String.valueOf(nliVar.c));
        }
        return sb.toString();
    }

    public static final kz3 D(yb3 yb3Var) {
        wb3 wb3VarR = yb3Var.R(xe8.L);
        kz3 kz3Var = wb3VarR instanceof kz3 ? (kz3) wb3VarR : null;
        return kz3Var == null ? tw3.a : kz3Var;
    }

    public static final String E(nli nliVar) {
        List list = nliVar.h;
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) ql2.K0(list)).length() == 0 ? "/" : (String) ql2.K0(list);
        }
        return ql2.R0(list, "/", null, null, null, 62);
    }

    public static final String F(nli nliVar) {
        StringBuilder sb = new StringBuilder();
        String str = nliVar.e;
        String str2 = nliVar.f;
        if (str != null) {
            sb.append(str);
            if (str2 != null) {
                sb.append(':');
                sb.append(str2);
            }
            sb.append("@");
        }
        return sb.toString();
    }

    public static final boolean G(d8e d8eVar) {
        w7e w7eVar = d8eVar.d;
        Object objG = w7eVar.q.g(i8e.M);
        if (objG == null) {
            objG = null;
        }
        poh pohVar = (poh) objG;
        y3a y3aVar = w7eVar.q;
        Object objG2 = y3aVar.g(i8e.A);
        if (objG2 == null) {
            objG2 = null;
        }
        hgd hgdVar = (hgd) objG2;
        boolean z = pohVar != null;
        Object objG3 = y3aVar.g(i8e.L);
        if (((Boolean) (objG3 != null ? objG3 : null)) == null || (hgdVar != null && hgdVar.a == 4)) {
            return z;
        }
        return true;
    }

    public static final String H(d8e d8eVar, Resources resources) {
        int iU;
        w7e w7eVar = d8eVar.d;
        Object objG = w7eVar.q.g(i8e.b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        y3a y3aVar = w7eVar.q;
        Object objG2 = y3aVar.g(i8e.M);
        if (objG2 == null) {
            objG2 = null;
        }
        poh pohVar = (poh) objG2;
        Object objG3 = y3aVar.g(i8e.A);
        if (objG3 == null) {
            objG3 = null;
        }
        hgd hgdVar = (hgd) objG3;
        if (pohVar != null) {
            int iOrdinal = pohVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    if (objG == null) {
                        objG = resources.getString(R.string.indeterminate);
                    }
                } else if (hgdVar != null && hgdVar.a == 2 && objG == null) {
                    objG = resources.getString(R.string.state_off);
                }
            } else if (hgdVar != null && hgdVar.a == 2 && objG == null) {
                objG = resources.getString(R.string.state_on);
            }
        }
        Object objG4 = y3aVar.g(i8e.L);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((hgdVar == null || hgdVar.a != 4) && objG == null) {
                objG = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        Object objG5 = y3aVar.g(i8e.c);
        if (objG5 == null) {
            objG5 = null;
        }
        a3c a3cVar = (a3c) objG5;
        if (a3cVar != null) {
            if (a3cVar != a3c.d) {
                if (objG == null) {
                    ti2 ti2Var = a3cVar.b;
                    float f2 = ti2Var.b;
                    float f3 = ti2Var.a;
                    float f4 = f2 - f3 == 0.0f ? 0.0f : (a3cVar.a - f3) / (ti2Var.b - f3);
                    if (f4 < 0.0f) {
                        f4 = 0.0f;
                    }
                    if (f4 > 1.0f) {
                        f4 = 1.0f;
                    }
                    if (f4 == 0.0f) {
                        iU = 0;
                    } else {
                        iU = f4 == 1.0f ? 100 : zsk.u(Math.round(f4 * 100.0f), 1, 99);
                    }
                    objG = resources.getString(R.string.template_percent, Integer.valueOf(iU));
                }
            } else if (objG == null) {
                objG = resources.getString(R.string.in_progress);
            }
        }
        k8e k8eVar = i8e.H;
        if (y3aVar.c(k8eVar)) {
            y3a y3aVar2 = new d8e(d8eVar.a, true, d8eVar.c, w7eVar).k().q;
            Object objG6 = y3aVar2.g(i8e.a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = y3aVar2.g(i8e.D);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = y3aVar2.g(k8eVar);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        Object objG9 = y3aVar2.g(i8e.v);
                        if (objG9 == null) {
                            objG9 = null;
                        }
                        CharSequence charSequence2 = (CharSequence) objG9;
                        if (charSequence2 == null || charSequence2.length() == 0) {
                            string = resources.getString(R.string.state_empty);
                        }
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final b40 I(d8e d8eVar) {
        w7e w7eVar = d8eVar.d;
        Object objG = w7eVar.q.g(i8e.H);
        if (objG == null) {
            objG = null;
        }
        b40 b40Var = (b40) objG;
        Object objG2 = w7eVar.q.g(i8e.D);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        return b40Var == null ? list != null ? (b40) ql2.M0(list) : null : b40Var;
    }

    public static final long J(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1417469352:
                return !lowerCase.equals("airing") ? -53326545875369984L : -71905839958458368L;
            case -1036972635:
                return !lowerCase.equals("returning series") ? -53326545875369984L : -71905839958458368L;
            case -551298755:
                return !lowerCase.equals("released") ? -53326545875369984L : -71905839958458368L;
            case -443085767:
                return lowerCase.equals("post production") ? -31166305629372416L : -53326545875369984L;
            case -123173735:
                return lowerCase.equals("canceled") ? -10914851928932352L : -53326545875369984L;
            case 96651962:
                return !lowerCase.equals("ended") ? -53326545875369984L : -10914851928932352L;
            case 476588369:
                return !lowerCase.equals("cancelled") ? -53326545875369984L : -10914851928932352L;
            case 656802452:
                return lowerCase.equals("in production") ? -8874081038368768L : -53326545875369984L;
            default:
                return -53326545875369984L;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Integer K(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1417469352:
                if (lowerCase.equals("airing")) {
                    return Integer.valueOf(R.string.filter_status_airing);
                }
                return null;
            case -1036972635:
                if (lowerCase.equals("returning series")) {
                    return Integer.valueOf(R.string.filter_status_returning);
                }
                return null;
            case -551298755:
                if (lowerCase.equals("released")) {
                    return Integer.valueOf(R.string.status_released);
                }
                return null;
            case -493887036:
                if (lowerCase.equals("planned")) {
                    return Integer.valueOf(R.string.filter_status_planned);
                }
                return null;
            case -443085767:
                if (lowerCase.equals("post production")) {
                    return Integer.valueOf(R.string.status_post_production);
                }
                return null;
            case -123173735:
                if (!lowerCase.equals("canceled")) {
                    return null;
                }
                break;
            case 96651962:
                if (lowerCase.equals("ended")) {
                    return Integer.valueOf(R.string.filter_status_ended);
                }
                return null;
            case 106669752:
                if (lowerCase.equals("pilot")) {
                    return Integer.valueOf(R.string.status_pilot);
                }
                return null;
            case 476588369:
                if (!lowerCase.equals("cancelled")) {
                    return null;
                }
                break;
            case 656802452:
                if (lowerCase.equals("in production")) {
                    return Integer.valueOf(R.string.filter_status_in_production);
                }
                return null;
            case 1549898572:
                if (lowerCase.equals("rumored")) {
                    return Integer.valueOf(R.string.status_rumored);
                }
                return null;
            default:
                return null;
        }
        return Integer.valueOf(R.string.filter_status_canceled);
    }

    public static final void L(qh7 qh7Var) {
        rn3.S(qh7Var).G();
    }

    public static final boolean M(d8e d8eVar, Resources resources, boolean z) {
        if (jn4.N(d8eVar) || z) {
            return false;
        }
        w7e w7eVar = d8eVar.d;
        if (w7eVar.u) {
            return true;
        }
        Object objG = w7eVar.q.g(i8e.a);
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        return !((list != null ? (String) ql2.M0(list) : null) == null && I(d8eVar) == null && H(d8eVar, resources) == null && !G(d8eVar)) && N(d8eVar);
    }

    public static final boolean N(d8e d8eVar) {
        if (!d8eVar.n()) {
            List listI = d8eVar.i((4 & 1) != 0 ? !d8eVar.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (bki.J((d8e) listI.get(i2))) {
                }
            }
            ci7 ci7VarV = d8eVar.c.v();
            while (true) {
                if (ci7VarV == null) {
                    ci7VarV = null;
                    break;
                }
                w7e w7eVarX = ci7VarV.x();
                if (w7eVarX != null && w7eVarX.u) {
                    break;
                }
                ci7VarV = ci7VarV.v();
            }
            return !(ci7VarV != null);
        }
        return false;
    }

    public static final ehd O(xw2 xw2Var, String str, Executor executor, et5 et5Var) {
        woi woiVar = woi.a;
        executor.getClass();
        d3a d3aVar = new d3a(0);
        lx1 lx1Var = new lx1();
        lx1Var.c = new qad();
        ox1 ox1Var = new ox1(lx1Var);
        lx1Var.b = ox1Var;
        lx1Var.a = lra.class;
        try {
            executor.execute(new zx3(xw2Var, str, et5Var, d3aVar, lx1Var));
            lx1Var.a = woiVar;
        } catch (Exception e2) {
            ox1Var.t.l(e2);
        }
        ehd ehdVar = new ehd();
        ehdVar.q = ox1Var;
        return ehdVar;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x036d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0397  */
    /* JADX WARN: Code duplicated, block: B:51:0x013c  */
    public static final kw6 P(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i2) throws XmlPullParserException, IOException {
        long jE;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        TypedArray typedArrayObtainStyledAttributes;
        int i8;
        TypedArray typedArrayObtainStyledAttributes2;
        int i9;
        int i10;
        xo1 h1gVar;
        xo1 h1gVar2;
        int i11;
        ColorStateList colorStateListC;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser2);
        bz bzVar = new bz();
        bzVar.c = xmlResourceParser2;
        bzVar.a = 0;
        gh ghVar = new gh();
        ghVar.b = new float[64];
        bzVar.e = ghVar;
        XmlResourceParser xmlResourceParser3 = (XmlResourceParser) bzVar.c;
        int[] iArr = i53.a;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        bzVar.o(typedArrayObtainAttributes.getChangingConfigurations());
        boolean z = !qt.G(xmlResourceParser2, "autoMirrored") ? false : typedArrayObtainAttributes.getBoolean(5, false);
        bzVar.o(typedArrayObtainAttributes.getChangingConfigurations());
        float fM = bzVar.m(typedArrayObtainAttributes, "viewportWidth", 7, 0.0f);
        float fM2 = bzVar.m(typedArrayObtainAttributes, "viewportHeight", 8, 0.0f);
        if (fM <= 0.0f) {
            throw new XmlPullParserException(bjb.D(typedArrayObtainAttributes.getPositionDescription(), "<VectorGraphic> tag requires viewportWidth > 0"));
        }
        if (fM2 <= 0.0f) {
            throw new XmlPullParserException(bjb.D(typedArrayObtainAttributes.getPositionDescription(), "<VectorGraphic> tag requires viewportHeight > 0"));
        }
        float dimension = typedArrayObtainAttributes.getDimension(3, 0.0f);
        bzVar.o(typedArrayObtainAttributes.getChangingConfigurations());
        float dimension2 = typedArrayObtainAttributes.getDimension(2, 0.0f);
        bzVar.o(typedArrayObtainAttributes.getChangingConfigurations());
        if (typedArrayObtainAttributes.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainAttributes.getValue(1, typedValue);
            if (typedValue.type == 2) {
                jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
            } else {
                if (xmlResourceParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
                    TypedValue typedValue2 = new TypedValue();
                    typedArrayObtainAttributes.getValue(1, typedValue2);
                    int i12 = typedValue2.type;
                    if (i12 == 2) {
                        throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue2);
                    }
                    colorStateListC = (i12 < 28 || i12 > 31) ? jn2.c(typedArrayObtainAttributes.getResources(), typedArrayObtainAttributes.getResourceId(1, 0), theme) : ColorStateList.valueOf(typedValue2.data);
                } else {
                    colorStateListC = null;
                }
                bzVar.o(typedArrayObtainAttributes.getChangingConfigurations());
                jE = colorStateListC != null ? ((long) colorStateListC.getDefaultColor()) << 32 : rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
            }
        } else {
            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
        }
        int i13 = typedArrayObtainAttributes.getInt(6, -1);
        bzVar.o(typedArrayObtainAttributes.getChangingConfigurations());
        if (i13 == -1) {
            i3 = 5;
        } else if (i13 == 3) {
            i3 = 3;
        } else if (i13 == 5) {
            i3 = 5;
        } else if (i13 != 9) {
            switch (i13) {
                case 14:
                    i3 = 13;
                    break;
                case 15:
                    i3 = 14;
                    break;
                case 16:
                    i3 = 12;
                    break;
                default:
                    i3 = 5;
                    break;
            }
        } else {
            i3 = 9;
        }
        float f2 = (dimension / resources.getDisplayMetrics().density) + 0.0f;
        float f3 = (dimension2 / resources.getDisplayMetrics().density) + 0.0f;
        typedArrayObtainAttributes.recycle();
        int i14 = 2;
        int i15 = 1;
        iw6 iw6Var = new iw6(null, f2, f3, fM, fM2, jE, i3, z, 1);
        int i16 = 0;
        while (xmlResourceParser2.getEventType() != i15) {
            if (xmlResourceParser2.getDepth() < i15) {
                i4 = 3;
                if (xmlResourceParser2.getEventType() == 3) {
                    return new kw6(iw6Var.b(), i2 | bzVar.a);
                }
            } else {
                i4 = 3;
            }
            gh ghVar2 = (gh) bzVar.e;
            int eventType = xmlResourceParser3.getEventType();
            ArrayList arrayList = iw6Var.i;
            int i17 = i15;
            if (eventType != i14) {
                if (eventType != i4) {
                    i6 = i14;
                    i5 = i16;
                    i15 = i17;
                } else if ("group".equals(xmlResourceParser3.getName())) {
                    int i18 = i16 + 1;
                    int i19 = 0;
                    while (i19 < i18) {
                        if (iw6Var.k) {
                            j17.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        hw6 hw6Var = (hw6) arrayList.remove(arrayList.size() - 1);
                        ((hw6) lra.m(i17, arrayList)).j.add(new ywi(hw6Var.a, hw6Var.b, hw6Var.c, hw6Var.d, hw6Var.e, hw6Var.f, hw6Var.g, hw6Var.h, hw6Var.i, hw6Var.j));
                        i19++;
                        i17 = 1;
                    }
                    int[] iArr2 = (int[]) bzVar.d;
                    if (iArr2 == null || (i11 = bzVar.b) == 0) {
                        i15 = 1;
                        i16 = 0;
                    } else {
                        int i20 = i11 - 1;
                        bzVar.b = i20;
                        i16 = iArr2[i20];
                        i15 = 1;
                    }
                    i6 = 2;
                } else {
                    i6 = i14;
                    i5 = i16;
                    i15 = 1;
                }
                i16 = i5;
            } else {
                String name = xmlResourceParser3.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    List listA = mp4.q;
                    if (iHashCode != -1649314686) {
                        i5 = i16;
                        if (iHashCode != 3433509) {
                            if (iHashCode == 98629247 && name.equals("group")) {
                                int[] iArr3 = i53.b;
                                TypedArray typedArrayObtainAttributes2 = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr3) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0);
                                bzVar.o(typedArrayObtainAttributes2.getChangingConfigurations());
                                float fM3 = bzVar.m(typedArrayObtainAttributes2, "rotation", 5, 0.0f);
                                float f4 = typedArrayObtainAttributes2.getFloat(1, 0.0f);
                                bzVar.o(typedArrayObtainAttributes2.getChangingConfigurations());
                                float f5 = typedArrayObtainAttributes2.getFloat(2, 0.0f);
                                bzVar.o(typedArrayObtainAttributes2.getChangingConfigurations());
                                float fM4 = bzVar.m(typedArrayObtainAttributes2, "scaleX", 3, 1.0f);
                                float fM5 = bzVar.m(typedArrayObtainAttributes2, "scaleY", 4, 1.0f);
                                float fM6 = bzVar.m(typedArrayObtainAttributes2, "translateX", 6, 0.0f);
                                float fM7 = bzVar.m(typedArrayObtainAttributes2, "translateY", 7, 0.0f);
                                String string = typedArrayObtainAttributes2.getString(0);
                                bzVar.o(typedArrayObtainAttributes2.getChangingConfigurations());
                                String str = string == null ? "" : string;
                                typedArrayObtainAttributes2.recycle();
                                if (iw6Var.k) {
                                    j17.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                }
                                arrayList.add(new hw6(str, fM3, f4, f5, fM4, fM5, fM6, fM7, listA, 512));
                                int[] iArrCopyOf = (int[]) bzVar.d;
                                if (iArrCopyOf == null) {
                                    iArrCopyOf = new int[4];
                                    bzVar.d = iArrCopyOf;
                                } else if (bzVar.b >= iArrCopyOf.length) {
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length << 1);
                                    bzVar.d = iArrCopyOf;
                                }
                                int i21 = bzVar.b;
                                bzVar.b = i21 + 1;
                                iArrCopyOf[i21] = i5;
                                i15 = 1;
                                i16 = 0;
                                i6 = 2;
                            }
                        } else if (name.equals("path")) {
                            int[] iArr4 = i53.c;
                            if (theme == null) {
                                typedArrayObtainStyledAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                                i8 = 0;
                            } else {
                                i8 = 0;
                                typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0);
                            }
                            bzVar.o(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                ds.i("No path data available");
                                return null;
                            }
                            String string2 = typedArrayObtainStyledAttributes2.getString(i8);
                            bzVar.o(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            String str2 = string2 == null ? "" : string2;
                            String string3 = typedArrayObtainStyledAttributes2.getString(2);
                            bzVar.o(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            if (string3 != null) {
                                listA = gh.a(ghVar2, string3);
                            }
                            List list = listA;
                            xv2 xv2VarL = bzVar.l(typedArrayObtainStyledAttributes2, theme, "fillColor", 1);
                            float fM8 = bzVar.m(typedArrayObtainStyledAttributes2, "fillAlpha", 12, 1.0f);
                            int i22 = !qt.G(xmlResourceParser3, "strokeLineCap") ? -1 : typedArrayObtainStyledAttributes2.getInt(8, -1);
                            bzVar.o(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            if (i22 == 0) {
                                i9 = 0;
                            } else if (i22 == 1) {
                                i9 = 1;
                            } else if (i22 == 2) {
                                i9 = 2;
                            } else {
                                i9 = 0;
                            }
                            int i23 = !qt.G(xmlResourceParser3, "strokeLineJoin") ? -1 : typedArrayObtainStyledAttributes2.getInt(9, -1);
                            bzVar.o(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            if (i23 == 0) {
                                i10 = 0;
                            } else if (i23 == 1) {
                                i10 = 1;
                            } else if (i23 == 2) {
                                i10 = 2;
                            } else {
                                i10 = 0;
                            }
                            float fM9 = bzVar.m(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 4.0f);
                            xv2 xv2VarL2 = bzVar.l(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                            float fM10 = bzVar.m(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                            float fM11 = bzVar.m(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                            float fM12 = bzVar.m(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                            float fM13 = bzVar.m(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                            float fM14 = bzVar.m(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                            int i24 = !qt.G(xmlResourceParser3, "fillType") ? 0 : typedArrayObtainStyledAttributes2.getInt(13, 0);
                            bzVar.o(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            typedArrayObtainStyledAttributes2.recycle();
                            Shader shader = (Shader) xv2VarL.u;
                            int i25 = xv2VarL.t;
                            if (shader != null) {
                                h1gVar = new yo1(shader);
                            } else {
                                h1gVar = i25 != 0 ? new h1g(((long) i25) << 32) : null;
                            }
                            Shader shader2 = (Shader) xv2VarL2.u;
                            int i26 = xv2VarL2.t;
                            if (shader2 != null) {
                                h1gVar2 = new yo1(shader2);
                            } else {
                                h1gVar2 = i26 != 0 ? new h1g(((long) i26) << 32) : null;
                            }
                            int i27 = i24 == 0 ? 0 : 1;
                            if (iw6Var.k) {
                                j17.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            ((hw6) lra.m(1, arrayList)).j.add(new cxi(str2, list, i27, h1gVar, fM8, h1gVar2, fM10, fM11, i9, i10, fM9, fM14, fM12, fM13));
                            i16 = i5;
                            i15 = 1;
                            i6 = 2;
                        }
                    } else {
                        i5 = i16;
                        i6 = 2;
                        if (name.equals("clip-path")) {
                            int[] iArr5 = i53.d;
                            if (theme == null) {
                                typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr5);
                                i7 = 0;
                            } else {
                                i7 = 0;
                                typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr5, 0, 0);
                            }
                            bzVar.o(typedArrayObtainStyledAttributes.getChangingConfigurations());
                            String string4 = typedArrayObtainStyledAttributes.getString(i7);
                            bzVar.o(typedArrayObtainStyledAttributes.getChangingConfigurations());
                            String str3 = string4 == null ? "" : string4;
                            i15 = 1;
                            String string5 = typedArrayObtainStyledAttributes.getString(1);
                            bzVar.o(typedArrayObtainStyledAttributes.getChangingConfigurations());
                            if (string5 != null) {
                                listA = gh.a(ghVar2, string5);
                            }
                            List list2 = listA;
                            typedArrayObtainStyledAttributes.recycle();
                            if (iw6Var.k) {
                                j17.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            arrayList.add(new hw6(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list2, 512));
                            i16 = i5 + 1;
                        } else {
                            i15 = 1;
                            i16 = i5;
                        }
                    }
                } else {
                    i5 = i16;
                }
                i15 = 1;
                i6 = 2;
                i16 = i5;
            }
            xmlResourceParser.next();
            xmlResourceParser2 = xmlResourceParser;
            i14 = i6;
        }
        return new kw6(iw6Var.b(), i2 | bzVar.a);
    }

    public static final int Q(pm7 pm7Var, boolean z) {
        int i2;
        int iA;
        if (z) {
            i2 = pm7Var.c();
            iA = pm7Var.f();
        } else {
            i2 = pm7Var.i();
            iA = pm7Var.a();
        }
        return iA + i2;
    }

    public static final yb3 R(hc3 hc3Var, yb3 yb3Var) {
        yb3 yb3VarZ = z(hc3Var.i(), yb3Var, true);
        ay3 ay3Var = xc4.a;
        return (yb3VarZ == ay3Var || yb3VarZ.R(xe8.L) != null) ? yb3VarZ : yb3VarZ.O(ay3Var);
    }

    public static vah S(String str) throws Exception {
        str.getClass();
        try {
            if (str.equals("z")) {
                str = "Z";
            }
            ZoneId zoneIdOf = ZoneId.of(str);
            zoneIdOf.getClass();
            return T(zoneIdOf);
        } catch (Exception e2) {
            if (e2 instanceof DateTimeException) {
                throw new pt3((DateTimeException) e2);
            }
            throw e2;
        }
    }

    public static vah T(ZoneId zoneId) {
        boolean zIsFixedOffset;
        if (zoneId instanceof ZoneOffset) {
            ZoneOffset zoneOffset = (ZoneOffset) zoneId;
            new wui(zoneOffset);
            return new of5(zoneOffset);
        }
        try {
            zIsFixedOffset = zoneId.getRules().isFixedOffset();
        } catch (ArrayIndexOutOfBoundsException unused) {
            zIsFixedOffset = false;
        }
        if (!zIsFixedOffset) {
            return new vah(zoneId);
        }
        ZoneId zoneIdNormalized = zoneId.normalized();
        zoneIdNormalized.getClass();
        new wui((ZoneOffset) zoneIdNormalized);
        return new of5(zoneId);
    }

    public static final Object U(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static mxf V(List list, List list2, Set set) {
        String str;
        String str2;
        list.getClass();
        list2.getClass();
        set.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            wbi wbiVar = (wbi) obj;
            if (g(wbiVar) != null && (str = wbiVar.f) != null && !xcg.X0(str) && (str2 = wbiVar.g) != null && !xcg.X0(str2)) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            String strG = g((wbi) obj2);
            strG.getClass();
            linkedHashSet.add(strG);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            if (((jwf) obj3).a() != null) {
                arrayList2.add(obj3);
            }
        }
        int iQ = kk8.Q(rl2.t0(arrayList2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj4 = arrayList2.get(i4);
            i4++;
            String strA = ((jwf) obj4).a();
            strA.getClass();
            linkedHashMap.put(strA, obj4);
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj5 = arrayList.get(i5);
            i5++;
            String strG2 = g((wbi) obj5);
            strG2.getClass();
            if (!linkedHashMap.containsKey(strG2)) {
                arrayList3.add(obj5);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj6 = arrayList.get(i6);
            i6++;
            wbi wbiVar2 = (wbi) obj6;
            String strG3 = g(wbiVar2);
            strG3.getClass();
            jwf jwfVar = (jwf) linkedHashMap.get(strG3);
            k3b k3bVar = null;
            if (jwfVar != null && !set.contains(jwfVar.d())) {
                k3bVar = new k3b(jwfVar, wbiVar2);
            }
            if (k3bVar != null) {
                arrayList4.add(k3bVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj7 : list2) {
            jwf jwfVar2 = (jwf) obj7;
            if (jwfVar2.a() != null && !ql2.E0(linkedHashSet, jwfVar2.a()) && !set.contains(jwfVar2.d())) {
                arrayList5.add(obj7);
            }
        }
        ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList5, 10));
        int size5 = arrayList5.size();
        while (i2 < size5) {
            Object obj8 = arrayList5.get(i2);
            i2++;
            String strA2 = ((jwf) obj8).a();
            strA2.getClass();
            arrayList6.add(strA2);
        }
        return new mxf(arrayList3, arrayList4, arrayList6);
    }

    public static final Object W(Object[] objArr, et5 et5Var, uu5 uu5Var, int i2) {
        return X(Arrays.copyOf(objArr, objArr.length), i53.f, et5Var, uu5Var, ((i2 << 6) & 7168) | 384);
    }

    public static final Object X(Object[] objArr, fnd fndVar, et5 et5Var, uu5 uu5Var, int i2) {
        Object[] objArr2;
        fnd fndVar2;
        Object obj;
        Object objE;
        long j2 = uu5Var.U;
        jn4.y(36);
        String string = Long.toString(j2, 36);
        string.getClass();
        fndVar.getClass();
        hkd hkdVar = (hkd) uu5Var.k(jkd.a);
        Object objT = uu5Var.T();
        Object obj2 = a13.a;
        if (objT == obj2) {
            Object objC = (hkdVar == null || (objE = hkdVar.e(string)) == null) ? null : fndVar.c(objE);
            if (objC == null) {
                objC = et5Var.b();
            }
            objArr2 = objArr;
            fndVar2 = fndVar;
            Object bkdVar = new bkd(fndVar2, hkdVar, string, objC, objArr2);
            uu5Var.t0(bkdVar);
            objT = bkdVar;
        } else {
            objArr2 = objArr;
            fndVar2 = fndVar;
        }
        bkd bkdVar2 = (bkd) objT;
        Object objB = Arrays.equals(objArr2, bkdVar2.w) ? bkdVar2.v : null;
        if (objB == null) {
            objB = et5Var.b();
        }
        boolean zI = uu5Var.i(bkdVar2) | ((((i2 & 112) ^ 48) > 32 && uu5Var.i(fndVar2)) || (i2 & 48) == 32) | uu5Var.i(hkdVar) | uu5Var.g(string) | uu5Var.i(objB) | uu5Var.i(objArr2);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj2) {
            Object[] objArr3 = objArr2;
            obj = objB;
            Object dj6Var = new dj6(bkdVar2, fndVar2, hkdVar, string, obj, objArr3, (byte) 1);
            uu5Var.t0(dj6Var);
            objT2 = dj6Var;
        } else {
            obj = objB;
        }
        jn4.p((et5) objT2, uu5Var);
        return obj;
    }

    public static final Object Y(Object[] objArr, fnd fndVar, et5 et5Var, uu5 uu5Var, int i2) {
        return X(Arrays.copyOf(objArr, objArr.length), fndVar, et5Var, uu5Var, (i2 & 112) | 384 | ((i2 << 3) & 7168));
    }

    public static final fkd Z(uu5 uu5Var) {
        ekd ekdVarL = i53.L(uu5Var);
        boolean zG = uu5Var.g(ekdVarL);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new fkd(new dkd(ekdVarL, (byte) 1), new cz2(-1320822745, true, new gv0((Object) ekdVarL, (byte) 6)));
            uu5Var.t0(objT);
        }
        return (fkd) objT;
    }

    public static yz a(float f2) {
        return new yz(Float.valueOf(f2), ick.i, Float.valueOf(0.01f), 8);
    }

    public static final lqd a0(uu5 uu5Var) {
        Object[] objArr = new Object[0];
        boolean zE = uu5Var.e(0);
        Object objT = uu5Var.T();
        if (zE || objT == a13.a) {
            objT = new vid((byte) 27);
            uu5Var.t0(objT);
        }
        return (lqd) Y(objArr, lqd.k, (et5) objT, uu5Var, 0);
    }

    public static final j23 b() {
        return new j23();
    }

    public static final Object b0(yb3 yb3Var, ut5 ut5Var) throws Throwable {
        ez4 ez4VarA;
        yb3 yb3VarZ;
        long jM0;
        xb3 xb3Var = xe8.L;
        ac3 ac3Var = (ac3) yb3Var.R(xb3Var);
        ip4 ip4Var = ip4.q;
        if (ac3Var == null) {
            ez4VarA = a8h.a();
            yb3VarZ = z(ip4Var, yb3Var.O(ez4VarA), true);
            ay3 ay3Var = xc4.a;
            if (yb3VarZ != ay3Var && yb3VarZ.R(xb3Var) == null) {
                yb3VarZ = yb3VarZ.O(ay3Var);
            }
        } else {
            ez4VarA = (ez4) a8h.a.get();
            yb3VarZ = z(ip4Var, yb3Var, true);
            ay3 ay3Var2 = xc4.a;
            if (yb3VarZ != ay3Var2 && yb3VarZ.R(xb3Var) == null) {
                yb3VarZ = yb3VarZ.O(ay3Var2);
            }
        }
        ak1 ak1Var = new ak1(yb3VarZ, Thread.currentThread(), ez4VarA);
        ak1Var.u0(lc3.q, ak1Var, ut5Var);
        ez4 ez4Var = ak1Var.x;
        if (ez4Var != null) {
            int i2 = ez4.x;
            ez4Var.l0(false);
        }
        while (true) {
            if (ez4Var != null) {
                try {
                    jM0 = ez4Var.m0();
                } catch (Throwable th) {
                    if (ez4Var != null) {
                        int i3 = ez4.x;
                        ez4Var.j0(false);
                    }
                    throw th;
                }
            } else {
                jM0 = Long.MAX_VALUE;
            }
            if (!(ak1Var.a0() instanceof qy6)) {
                break;
            }
            LockSupport.parkNanos(ak1Var, jM0);
            if (Thread.interrupted()) {
                ak1Var.F(new InterruptedException());
            }
        }
        if (ez4Var != null) {
            int i4 = ez4.x;
            ez4Var.j0(false);
        }
        Object objA = ea7.a(ak1Var.a0());
        vv2 vv2Var = objA instanceof vv2 ? (vv2) objA : null;
        if (vv2Var == null) {
            return objA;
        }
        throw vv2Var.a;
    }

    public static void c(StringBuilder sb, Object obj, gt5 gt5Var) {
        if (gt5Var != null) {
            sb.append((CharSequence) gt5Var.j(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static sr9 c0(sr9 sr9Var, lqd lqdVar, boolean z) {
        dsa dsaVar = dsa.q;
        dsa dsaVar2 = z ? dsaVar : dsa.t;
        c3a c3aVar = lqdVar.e;
        pr9 pr9Var = pr9.q;
        return sr9Var.K(dsaVar2 == dsaVar ? dtk.g(pr9Var, dl6.c) : dtk.g(pr9Var, dl6.b)).K(new nqd(null, null, null, c3aVar, dsaVar2, lqdVar, true, true)).K(new hrd(lqdVar, z));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    public static final void d(nli nliVar, StringBuilder sb) {
        sb.append((CharSequence) nliVar.d().q);
        String str = nliVar.d().q;
        switch (str) {
            case "mailto":
                String strF = F(nliVar);
                String str2 = nliVar.a;
                sb.append(":");
                sb.append((CharSequence) strF);
                sb.append((CharSequence) str2);
                break;
            case "tel":
                String str3 = nliVar.a;
                sb.append(":");
                sb.append((CharSequence) str3);
                break;
            case "data":
                String str4 = nliVar.a;
                sb.append(":");
                sb.append((CharSequence) str4);
                break;
            case "file":
                String str5 = nliVar.a;
                String strE = E(nliVar);
                sb.append("://");
                sb.append((CharSequence) str5);
                if (!xcg.p1(strE, '/')) {
                    sb.append('/');
                }
                sb.append((CharSequence) strE);
                rn3.q(sb, "", nliVar.i, nliVar.b);
            case "about":
                String str6 = nliVar.a;
                sb.append(":");
                sb.append((CharSequence) str6);
                break;
            default:
                if (str.equals("mailto")) {
                    String strF2 = F(nliVar);
                    String str7 = nliVar.a;
                    sb.append(":");
                    sb.append((CharSequence) strF2);
                    sb.append((CharSequence) str7);
                    break;
                }
                sb.append("://");
                sb.append((CharSequence) C(nliVar));
                rn3.q(sb, E(nliVar), nliVar.i, nliVar.b);
                if (nliVar.g.length() > 0) {
                    sb.append('#');
                    sb.append((CharSequence) nliVar.g);
                    break;
                }
                break;
        }
    }

    public static final long e(long j2) {
        return ((long) rn3.Y(j2)) & 4294967295L;
    }

    public static final void e0(nli nliVar, String str) {
        List arrayList;
        if (xcg.X0(str)) {
            arrayList = mp4.q;
        } else {
            arrayList = str.equals("/") ? oli.a : new ArrayList(xcg.l1(str, new char[]{'/'}, 6));
        }
        arrayList.getClass();
        nliVar.h = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void f(la3 la3Var) {
        mz3 mz3Var;
        if (la3Var instanceof mz3) {
            mz3Var = (mz3) la3Var;
            int i2 = mz3Var.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mz3Var.w = i2 - Integer.MIN_VALUE;
            } else {
                mz3Var = new mz3(la3Var);
            }
        } else {
            mz3Var = new mz3(la3Var);
        }
        Object obj = mz3Var.v;
        int i3 = mz3Var.w;
        if (i3 == 0) {
            d26.N(obj);
            mz3Var.w = 1;
            fy1 fy1Var = new fy1(1, ayc.J(mz3Var));
            fy1Var.w();
            if (fy1Var.t() == jc3.q) {
                return;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            d26.N(obj);
        }
        qp3.j();
    }

    public static int f0(int i2) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i2) * (-862048943)), 15)) * 461845907);
    }

    public static String g(wbi wbiVar) {
        wbiVar.getClass();
        zbi zbiVar = wbiVar.e;
        if (zbiVar != null) {
            long jA = zbiVar.a();
            Long lValueOf = Long.valueOf(jA);
            if (jA <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                return String.valueOf(lValueOf.longValue());
            }
        }
        return null;
    }

    public static final long g0(long j2) {
        xw2 xw2Var = uk4.t;
        boolean z = j2 > 0;
        if (z) {
            return uk4.d(uk4.h(j2, bki.e0(999999L, yk4.NANOSECONDS)));
        }
        if (!z) {
            return 0L;
        }
        qp3.c();
        return 0L;
    }

    public static final void h(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            ds.l(bjb.i(i2, i3, "index: ", ", size: "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h0(qh7 qh7Var, gt5 gt5Var) {
        gca gcaVar;
        if (!((rr9) qh7Var).q.F || (gcaVar = rn3.P(qh7Var, 2).P) == null) {
            return;
        }
        gcaVar.Q1(gt5Var, true);
    }

    public static final void i(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            ds.l(bjb.i(i2, i3, "index: ", ", size: "));
        }
    }

    public static final ioi i0(ja3 ja3Var, yb3 yb3Var, Object obj) {
        ioi ioiVar = null;
        if ((ja3Var instanceof kc3) && yb3Var.R(ky1.v) != null) {
            kc3 kc3VarE = (kc3) ja3Var;
            while (!(kc3VarE instanceof pc4) && (kc3VarE = kc3VarE.e()) != null) {
                if (kc3VarE instanceof ioi) {
                    ioiVar = (ioi) kc3VarE;
                    break;
                }
            }
            if (ioiVar != null) {
                ioiVar.y0(yb3Var, obj);
            }
        }
        return ioiVar;
    }

    public static final void j(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            vbd.j(i4, cg5.s(i2, i3, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            ds.i(bjb.i(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static final List j0(int i2, int i3, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return mp4.q;
        }
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            pm7 pm7Var = (pm7) arrayList.get(i4);
            int index = pm7Var.getIndex();
            if (i2 <= index && index <= i3) {
                arrayList2.add(pm7Var);
            }
        }
        ul2.w0(arrayList2, j);
        return arrayList2;
    }

    public static /* synthetic */ boolean k0(int i2, okk okkVar, StringBuilder sb) {
        if (i2 - 1 != 0 || okkVar == okk.a) {
            return false;
        }
        sb.append(okkVar.a());
        sb.append('.');
        sb.append(okkVar.b());
        sb.append(':');
        sb.append(okkVar.c());
        return true;
    }

    public static opb m(vgl vglVar, List list, hc3 hc3Var, et5 et5Var) {
        list.getClass();
        byte b2 = 4;
        fb5 fb5Var = new fb5(xe8.V, new qz4((byte) 5), new x06(et5Var, b2));
        yb3 yb3VarO = hc3Var.i().R(akd.H) == null ? hc3Var.i().O(ick.i()) : hc3Var.i();
        yb3VarO.getClass();
        xw2 xw2Var = new xw2((byte) 24);
        sc3 sc3Var = vglVar;
        if (vglVar == null) {
            sc3Var = xw2Var;
        }
        return new opb(new opb(new mp3(fb5Var, bn1.N(new vt(ql2.f1(mp4.q, list), null, b2)), sc3Var, yb3VarO)));
    }

    public static final xs4 n(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr) {
        enumArr.getClass();
        ts4 ts4Var = new ts4(str, enumArr.length);
        int length = enumArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Enum r5 = enumArr[i2];
            int i4 = i3 + 1;
            String strName = (String) ze0.R0(i3, strArr);
            if (strName == null) {
                strName = r5.name();
            }
            ts4Var.l(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) ze0.R0(i3, annotationArr);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    ts4Var.m(annotation);
                }
            }
            i2++;
            i3 = i4;
        }
        xs4 xs4Var = new xs4(str, enumArr);
        xs4Var.c = ts4Var;
        return xs4Var;
    }

    public static vah o() {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        zoneIdSystemDefault.getClass();
        return T(zoneIdSystemDefault);
    }

    public static final Object p(long j2, ja3 ja3Var) {
        if (j2 > 0) {
            fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
            fy1Var.w();
            if (j2 < Long.MAX_VALUE) {
                D(fy1Var.w).i(j2, fy1Var);
            }
            Object objT = fy1Var.t();
            if (objT == jc3.q) {
                return objT;
            }
        }
        return woi.a;
    }

    public static final Object q(long j2, ojg ojgVar) {
        Object objP = p(g0(j2), ojgVar);
        return objP == jc3.q ? objP : woi.a;
    }

    public static final long r(long j2, long j3, boolean z) {
        long jE = e(j2);
        long jE2 = e(j3);
        return ick.J(new a4g(((jE >> 16) & 255) / 255.0f, ((jE >> 8) & 255) / 255.0f, (jE & 255) / 255.0f), new a4g(((jE2 >> 16) & 255) / 255.0f, ((jE2 >> 8) & 255) / 255.0f, (jE2 & 255) / 255.0f), 4.5f, z).a() << 32;
    }

    public static final long s(long j2, long j3, boolean z) {
        long jE = e(j2);
        long jE2 = e(j3);
        return ick.J(new a4g(((jE >> 16) & 255) / 255.0f, ((jE >> 8) & 255) / 255.0f, (jE & 255) / 255.0f), new a4g(((jE2 >> 16) & 255) / 255.0f, ((jE2 >> 8) & 255) / 255.0f, (jE2 & 255) / 255.0f), 4.5f, z).a() << 32;
    }

    public static final long t(long j2, long j3, boolean z) {
        long jE = e(j2);
        long jE2 = e(j3);
        return ick.z0(new a4g(((jE >> 16) & 255) / 255.0f, ((jE >> 8) & 255) / 255.0f, (jE & 255) / 255.0f), new a4g(((jE2 >> 16) & 255) / 255.0f, ((jE2 >> 8) & 255) / 255.0f, (jE2 & 255) / 255.0f), z ? 2.0f : 1.7f).a() << 32;
    }

    public static final boolean u(d8e d8eVar) {
        return !d8eVar.k().q.c(i8e.j);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object v(rg5 rg5Var, ja3 ja3Var) {
        gi5 gi5Var;
        o1d o1dVar;
        k e2;
        ei5 ei5Var;
        if (ja3Var instanceof gi5) {
            gi5Var = (gi5) ja3Var;
            int i2 = gi5Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gi5Var.y = i2 - Integer.MIN_VALUE;
            } else {
                gi5Var = new gi5(ja3Var);
            }
        } else {
            gi5Var = new gi5(ja3Var);
        }
        Object obj = gi5Var.x;
        int i3 = gi5Var.y;
        mu5 mu5Var = aka.a;
        if (i3 == 0) {
            d26.N(obj);
            o1dVar = new o1d();
            o1dVar.q = mu5Var;
            ei5 ei5Var2 = new ei5(o1dVar, (byte) 0);
            try {
                gi5Var.v = o1dVar;
                gi5Var.w = ei5Var2;
                gi5Var.y = 1;
                Object objA = rg5Var.a(ei5Var2, gi5Var);
                Object obj2 = jc3.q;
                if (objA == obj2) {
                    return obj2;
                }
            } catch (k e3) {
                e2 = e3;
                ei5Var = ei5Var2;
                if (e2.q == ei5Var) {
                    throw e2;
                }
                yb3 yb3Var = gi5Var.t;
                yb3Var.getClass();
                ick.O(yb3Var);
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ei5Var = gi5Var.w;
            o1dVar = gi5Var.v;
            try {
                d26.N(obj);
            } catch (k e4) {
                e2 = e4;
                if (e2.q == ei5Var) {
                    throw e2;
                }
                yb3 yb3Var2 = gi5Var.t;
                yb3Var2.getClass();
                ick.O(yb3Var2);
            }
        }
        Object obj3 = o1dVar.q;
        if (obj3 != mu5Var) {
            return obj3;
        }
        vbd.m("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object w(rg5 rg5Var, ut5 ut5Var, ja3 ja3Var) {
        hi5 hi5Var;
        o1d o1dVar;
        k e2;
        b83 b83Var;
        if (ja3Var instanceof hi5) {
            hi5Var = (hi5) ja3Var;
            int i2 = hi5Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hi5Var.y = i2 - Integer.MIN_VALUE;
            } else {
                hi5Var = new hi5(ja3Var);
            }
        } else {
            hi5Var = new hi5(ja3Var);
        }
        Object obj = hi5Var.x;
        int i3 = hi5Var.y;
        mu5 mu5Var = aka.a;
        if (i3 == 0) {
            d26.N(obj);
            o1d o1dVar2 = new o1d();
            o1dVar2.q = mu5Var;
            b83 b83Var2 = new b83((Object) ut5Var, (Object) o1dVar2, (byte) 4);
            try {
                hi5Var.v = o1dVar2;
                hi5Var.w = b83Var2;
                hi5Var.y = 1;
                Object objA = rg5Var.a(b83Var2, hi5Var);
                Object obj2 = jc3.q;
                if (objA == obj2) {
                    return obj2;
                }
                o1dVar = o1dVar2;
            } catch (k e3) {
                o1dVar = o1dVar2;
                e2 = e3;
                b83Var = b83Var2;
                if (e2.q == b83Var) {
                    throw e2;
                }
                yb3 yb3Var = hi5Var.t;
                yb3Var.getClass();
                ick.O(yb3Var);
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b83Var = hi5Var.w;
            o1dVar = hi5Var.v;
            try {
                d26.N(obj);
            } catch (k e4) {
                e2 = e4;
                if (e2.q == b83Var) {
                    throw e2;
                }
                yb3 yb3Var2 = hi5Var.t;
                yb3Var2.getClass();
                ick.O(yb3Var2);
            }
        }
        Object obj3 = o1dVar.q;
        if (obj3 != mu5Var) {
            return obj3;
        }
        vbd.m("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object x(rg5 rg5Var, la3 la3Var) {
        ii5 ii5Var;
        o1d o1dVar;
        k e2;
        ei5 ei5Var;
        if (la3Var instanceof ii5) {
            ii5Var = (ii5) la3Var;
            int i2 = ii5Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ii5Var.y = i2 - Integer.MIN_VALUE;
            } else {
                ii5Var = new ii5(la3Var);
            }
        } else {
            ii5Var = new ii5(la3Var);
        }
        Object obj = ii5Var.x;
        int i3 = ii5Var.y;
        byte b2 = 1;
        if (i3 == 0) {
            d26.N(obj);
            o1dVar = new o1d();
            ei5 ei5Var2 = new ei5(o1dVar, b2);
            try {
                ii5Var.v = o1dVar;
                ii5Var.w = ei5Var2;
                ii5Var.y = 1;
                Object objA = rg5Var.a(ei5Var2, ii5Var);
                Object obj2 = jc3.q;
                if (objA == obj2) {
                    return obj2;
                }
            } catch (k e3) {
                e2 = e3;
                ei5Var = ei5Var2;
                if (e2.q == ei5Var) {
                    throw e2;
                }
                yb3 yb3Var = ii5Var.t;
                yb3Var.getClass();
                ick.O(yb3Var);
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ei5Var = ii5Var.w;
            o1dVar = ii5Var.v;
            try {
                d26.N(obj);
            } catch (k e4) {
                e2 = e4;
                if (e2.q == ei5Var) {
                    throw e2;
                }
                yb3 yb3Var2 = ii5Var.t;
                yb3Var2.getClass();
                ick.O(yb3Var2);
            }
        }
        return o1dVar.q;
    }

    public static final long y(float f2, float f3, long j2, long j3, boolean z) {
        long jE = e(j2);
        long jE2 = e(j3);
        a4g a4gVar = new a4g(((jE2 >> 16) & 255) / 255.0f, ((jE2 >> 8) & 255) / 255.0f, (jE2 & 255) / 255.0f);
        return ick.J(ick.z0(new a4g(((jE >> 16) & 255) / 255.0f, ((jE >> 8) & 255) / 255.0f, (jE & 255) / 255.0f), a4gVar, f3), a4gVar, f2, z).a() << 32;
    }

    public static final yb3 z(yb3 yb3Var, yb3 yb3Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        byte b2 = 23;
        boolean zBooleanValue = ((Boolean) yb3Var.B(new e00(b2), bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) yb3Var2.B(new e00(b2), bool)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return yb3Var.O(yb3Var2);
        }
        e00 e00Var = new e00((byte) 24);
        ip4 ip4Var = ip4.q;
        yb3 yb3Var3 = (yb3) yb3Var.B(e00Var, ip4Var);
        Object objB = yb3Var2;
        if (zBooleanValue2) {
            objB = yb3Var2.B(new e00((byte) 25), ip4Var);
        }
        return yb3Var3.O((yb3) objB);
    }

    public Object B(fgc fgcVar) {
        throw new IllegalStateException("");
    }

    public void d0(fgc fgcVar, Object obj) {
        throw new IllegalStateException("");
    }

    public abstract List k(String str, List list);

    public boolean l(fgc fgcVar) {
        return false;
    }
}
