package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.common.api.Status;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class e9e {
    public static final cz2 a = new cz2(651071448, false, new hz2(0));
    public static final StackTraceElement[] b = new StackTraceElement[0];
    public static final dvg c = new dvg(0);
    public static Boolean d;

    public static final Object A(ha7 ha7Var, wa7 wa7Var, id7 id7Var, tmb tmbVar) {
        jv3 ac7Var;
        ha7Var.getClass();
        wa7Var.getClass();
        id7Var.getClass();
        if (tmbVar == null) {
            tmbVar = null;
        }
        String strG = tmbVar != null ? tmbVar.g() : null;
        if (wa7Var instanceof pb7) {
            ac7Var = new jc7(ha7Var, (pb7) wa7Var, id7Var.e(), strG, 16);
        } else if (wa7Var instanceof ja7) {
            ac7Var = new lc7(ha7Var, (ja7) wa7Var);
        } else {
            if (!(wa7Var instanceof jb7) && !wa7Var.equals(mb7.INSTANCE)) {
                qp3.c();
                return null;
            }
            ac7Var = new ac7(ha7Var, (zb7) wa7Var);
        }
        return ac7Var.e(id7Var);
    }

    public static final Object B(ha7 ha7Var, String str, pb7 pb7Var, id7 id7Var) {
        ha7Var.getClass();
        str.getClass();
        i9e i9eVarE = id7Var.e();
        return new jc7(ha7Var, pb7Var, i9eVarE, str, i9eVarE).e(id7Var);
    }

    public static final hz5 C(fz5 fz5Var, dz5 dz5Var) {
        fz5Var.getClass();
        dz5Var.getClass();
        return new hz5(D(dz5Var, fz5Var, 0.0f, ty5.z), D(dz5Var, fz5Var, 1.0f, uy5.z), D(dz5Var, fz5Var, 0.0f, vy5.z), D(dz5Var, fz5Var, 1.0f, wy5.z), D(dz5Var, fz5Var, 1.0f, xy5.z));
    }

    public static final r0b D(dz5 dz5Var, fz5 fz5Var, float f, gt5 gt5Var) {
        t06 t06Var;
        t06 t06Var2;
        t06 t06Var3;
        r0b r0bVar = new r0b(null, null, null, f);
        boolean z = dz5Var.c;
        ez5 ez5Var = fz5Var.a;
        if (z && ez5Var != null && (t06Var3 = (t06) gt5Var.j(ez5Var.b)) != null) {
            r0bVar = new r0b(gz5.q, ez5Var, t06Var3, f);
        }
        boolean z2 = true;
        boolean z3 = dz5Var.a || dz5Var.b;
        ez5 ez5Var2 = fz5Var.b;
        if (z3 && ez5Var2 != null && (t06Var2 = (t06) gt5Var.j(ez5Var2.b)) != null) {
            r0bVar = new r0b(gz5.t, ez5Var2, t06Var2, f);
        }
        if (!dz5Var.d && !dz5Var.e) {
            z2 = false;
        }
        ez5 ez5Var3 = fz5Var.c;
        return (!z2 || ez5Var3 == null || (t06Var = (t06) gt5Var.j(ez5Var3.b)) == null) ? r0bVar : new r0b(gz5.u, ez5Var3, t06Var, f);
    }

    public static int E(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static final ez5 F(fz5 fz5Var, gz5 gz5Var) {
        int i = gz5Var == null ? -1 : sy5.a[gz5Var.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return fz5Var.a;
        }
        if (i == 2) {
            return fz5Var.b;
        }
        if (i == 3) {
            return fz5Var.c;
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
      (r0v0 int) from 0x0007: SWITCH (r0v0 int)
     case -1811142716: goto B:96:0x0104
     case -1811142715: goto B:92:0x00f9
     case -1811142714: goto B:88:0x00ee
     case -1811142713: goto B:84:0x00e3
     case -1811142712: goto B:80:0x00d8
     case -1811142711: goto B:76:0x00cd
     case -1811142710: goto B:72:0x00c2
     case -1811142709: goto B:68:0x00b7
     case -1811142708: goto B:64:0x00ac
     case -1811142707: goto B:60:0x00a1
     default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
      (r0v0 int) from 0x000a: SWITCH (r0v0 int)
     case -1811142685: goto B:56:0x0096
     case -1811142684: goto B:52:0x008b
     case -1811142683: goto B:48:0x0080
     default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
      (r0v0 int) from 0x000d: SWITCH (r0v0 int)
     case 80123371: goto B:44:0x0075
     case 80123372: goto B:40:0x006a
     case 80123373: goto B:36:0x005f
     case 80123374: goto B:32:0x0054
     case 80123375: goto B:28:0x0049
     case 80123376: goto B:24:0x003e
     case 80123377: goto B:20:0x0033
     case 80123378: goto B:16:0x0028
     case 80123379: goto B:12:0x001d
     case 80123380: goto B:8:0x0012
     default: goto B:313:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String G(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "Companion";
            case "java.lang.Integer":
                return "Int";
            case "java.lang.Cloneable":
                return "Cloneable";
            case "java.lang.annotation.Annotation":
                return "Annotation";
            case "java.lang.Comparable":
                return "Comparable";
            case "java.util.Map":
                return "Map";
            case "java.util.Set":
                return "Set";
            case "double":
                return "Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "Companion";
            case "java.lang.CharSequence":
                return "CharSequence";
            case "java.util.Collection":
                return "Collection";
            case "java.lang.Float":
                return "Float";
            case "java.lang.Short":
                return "Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "Companion";
            case "java.util.Map$Entry":
                return "Entry";
            case "int":
                return "Int";
            case "byte":
                return "Byte";
            case "char":
                return "Char";
            case "long":
                return "Long";
            case "boolean":
                return "Boolean";
            case "java.util.List":
                return "List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "Companion";
            case "float":
                return "Float";
            case "short":
                return "Short";
            case "java.lang.Character":
                return "Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "Companion";
            case "java.lang.Boolean":
                return "Boolean";
            case "java.lang.Byte":
                return "Byte";
            case "java.lang.Enum":
                return "Enum";
            case "java.lang.Long":
                return "Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "Companion";
            case "java.util.Iterator":
                return "Iterator";
            case "java.util.ListIterator":
                return "ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "Companion";
            case "java.lang.Double":
                return "Double";
            case "java.lang.Number":
                return "Number";
            case "java.lang.Object":
                return "Any";
            case "java.lang.String":
                return "String";
            case "java.lang.Iterable":
                return "Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "Companion";
            case "java.lang.Throwable":
                return "Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static Icon H(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        InputStream inputStreamOpenInputStream;
        int i = iconCompat.a;
        String strM = null;
        switch (i) {
            case -1:
                return (Icon) iconCompat.b;
            case 0:
            default:
                ds.i("Unknown type");
                return null;
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.b);
                break;
            case 2:
                if (i == -1) {
                    Object obj = iconCompat.b;
                    if (Build.VERSION.SDK_INT >= 28) {
                        strM = l50.m(obj);
                    } else {
                        try {
                            strM = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e) {
                            Log.e("IconCompat", "Unable to get icon package", e);
                        } catch (NoSuchMethodException e2) {
                            Log.e("IconCompat", "Unable to get icon package", e2);
                        } catch (InvocationTargetException e3) {
                            Log.e("IconCompat", "Unable to get icon package", e3);
                        }
                    }
                } else {
                    if (i != 2) {
                        w46.u("called getResPackage() on ", iconCompat);
                        return null;
                    }
                    String str = iconCompat.j;
                    strM = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.b).split(":", -1)[0] : iconCompat.j;
                }
                iconCreateWithBitmap = Icon.createWithResource(strM, iconCompat.e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.b, iconCompat.e, iconCompat.f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.b);
                break;
            case 5:
                int i2 = Build.VERSION.SDK_INT;
                Object obj2 = iconCompat.b;
                iconCreateWithBitmap = i2 < 26 ? Icon.createWithBitmap(IconCompat.a((Bitmap) obj2, false)) : p37.f((Bitmap) obj2);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = qg.a(iconCompat.e());
                } else {
                    if (context == null) {
                        fn2.f("Context is required to resolve the file uri of the icon: ", iconCompat.e());
                        return null;
                    }
                    Uri uriE = iconCompat.e();
                    String scheme = uriE.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriE);
                        } catch (Exception e4) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriE, e4);
                            inputStreamOpenInputStream = null;
                        }
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) iconCompat.b));
                        } catch (FileNotFoundException e5) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriE, e5);
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        w46.p("Cannot load adaptive icon from uri: ", iconCompat.e());
                        return null;
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(inputStreamOpenInputStream), false));
                    } else {
                        iconCreateWithBitmap = p37.f(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                    }
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.h;
        if (mode != IconCompat.k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public static final JSONObject I(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Map map2 = (Map) entry.getValue();
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry2 : map2.entrySet()) {
                jSONObject2.put((String) entry2.getKey(), ((beg) entry2.getValue()).d());
            }
            jSONObject.put(str, jSONObject2);
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("attributes", jSONObject);
        return jSONObject3;
    }

    public static final scb J(ggc[] ggcVarArr, scb scbVar, scb scbVar2) {
        rcb rcbVarBuilder = scb.v.builder();
        for (ggc ggcVar : ggcVarArr) {
            egc egcVar = ggcVar.a;
            if (ggcVar.g || !scbVar.containsKey(egcVar)) {
                rcbVarBuilder.put(egcVar, egcVar.c(ggcVar, (nwi) scbVar2.get(egcVar)));
            }
        }
        return rcbVarBuilder.f();
    }

    public static final rma K(long j) {
        rma rmaVar = new rma(j);
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            return rmaVar;
        }
        return null;
    }

    public static final float L(float f) {
        if (Math.abs(f) > Float.MAX_VALUE) {
            return 1.0f;
        }
        if (f > 0.0f) {
            return f;
        }
        return Float.MIN_VALUE;
    }

    public static owi M(int i, String str) {
        return new owi(new d37(0, 0, 0, 0), str);
    }

    public static int N(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 2048) {
                try {
                    int i3 = l5l.a;
                    int length2 = str.length();
                    int i4 = 0;
                    while (i < length2) {
                        char cCharAt2 = str.charAt(i);
                        if (cCharAt2 < 2048) {
                            i4 += (127 - cCharAt2) >>> 31;
                        } else {
                            i4 += 2;
                            if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                                if (Character.codePointAt(str, i) < 65536) {
                                    throw new j5l("Unpaired surrogate at index " + i + " of " + length2);
                                }
                                i++;
                            }
                        }
                        i++;
                    }
                    i2 += i4;
                    break;
                } catch (j5l unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            i2 += (127 - cCharAt) >>> 31;
            i++;
        }
        if (i2 >= length) {
            return i2;
        }
        vbd.k(((long) i2) + 4294967296L);
        return 0;
    }

    public static vi1 a(rt6 rt6Var, int i) {
        vi1 vi1Var = new vi1(rt6Var, (((long) ((hv) rt6Var).a.getWidth()) << 32) | (((long) ((hv) rt6Var).a.getHeight()) & 4294967295L));
        vi1Var.z = i;
        return vi1Var;
    }

    public static final void b(Object obj, int i, vm7 vm7Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(872548579);
        int i3 = (uu5Var.i(obj) ? 4 : 2) | i2 | (uu5Var.e(i) ? 32 : 16) | (uu5Var.i(vm7Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zG = uu5Var.g(obj) | ((i3 & 896) == 256 || uu5Var.g(vm7Var));
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (zG || objT == obj2) {
                objT = new um7(obj, vm7Var);
                uu5Var.t0(objT);
            }
            um7 um7Var = (um7) objT;
            um7Var.c = i;
            f4b f4bVar = um7Var.g;
            egc egcVar = bib.a;
            um7 um7Var2 = (um7) uu5Var.k(egcVar);
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                if (um7Var2 != ((um7) f4bVar.getValue())) {
                    f4bVar.setValue(um7Var2);
                    if (um7Var.d > 0) {
                        um7 um7Var3 = um7Var.e;
                        if (um7Var3 != null) {
                            um7Var3.b();
                        }
                        if (um7Var2 != null) {
                            um7Var2.a();
                        } else {
                            um7Var2 = null;
                        }
                        um7Var.e = um7Var2;
                    }
                }
                xw2.x(syfVarR, syfVarU, gt5VarE);
                boolean zG2 = uu5Var.g(um7Var);
                Object objT2 = uu5Var.T();
                if (zG2 || objT2 == obj2) {
                    objT2 = new pn6(um7Var, (byte) 6);
                    uu5Var.t0(objT2);
                }
                jn4.c(um7Var, (gt5) objT2, uu5Var);
                ick.c(egcVar.a(um7Var), cz2Var, uu5Var, 56);
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2(obj, i, vm7Var, cz2Var, i2);
        }
    }

    public static final void c(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(441837433);
        byte b2 = 2;
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            Object obj2 = objT;
            if (objT == obj) {
                wg8 wg8Var = new wg8();
                wg8Var.q = null;
                uu5Var.t0(wg8Var);
                obj2 = wg8Var;
            }
            wg8 wg8Var2 = (wg8) obj2;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new za7((byte) 15);
                uu5Var.t0(objT2);
            }
            et5 et5Var = (et5) objT2;
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            mn6 mn6Var = new mn6((byte) 19);
            if (uu5Var.T) {
                uu5Var.b(new m0(mn6Var, (byte) 14), woi.a);
            }
            tl8.P(new hl7(b2), uu5Var, wg8Var2);
            cz2Var.g(wg8Var2, uu5Var, 48);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new h26(cz2Var, i, (byte) 3);
        }
    }

    public static final void d(hpc hpcVar, boolean z, uu5 uu5Var, final int i) {
        final boolean z2;
        int i2;
        hpc hpcVar2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1530220858);
        int i3 = i | 2 | (uu5Var2.h(z) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                i2 = i3 & (-15);
                hpcVar2 = (hpc) d26.R(r1d.a(hpc.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var2.b0();
                i2 = i3 & (-15);
                hpcVar2 = hpcVar;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(hpcVar2.d, uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            gpc gpcVar = (gpc) e4aVarB.getValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zG = uu5Var2.g(e4aVarB) | ((i2 & 112) == 32);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new xl1(z, e4aVarB, e4aVar, null, (byte) 1);
                uu5Var2.t0(objT2);
            }
            jn4.i(gpcVar, boolValueOf, (ut5) objT2, uu5Var2);
            gpc gpcVar2 = (gpc) e4aVarB.getValue();
            if (!((Boolean) e4aVar.getValue()).booleanValue() || gpcVar2 == null) {
                hpcVar = hpcVar2;
                z2 = z;
                uu5Var2.i0(-25948996);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-26176753);
                String str = gpcVar2.b;
                boolean zI = uu5Var2.i(hpcVar2);
                Object objT3 = uu5Var2.T();
                if (zI || objT3 == jy1Var) {
                    objT3 = new qs7(hpcVar2, (byte) 15);
                    uu5Var2.t0(objT3);
                }
                et5 et5Var = (et5) objT3;
                boolean zI2 = uu5Var2.i(hpcVar2);
                Object objT4 = uu5Var2.T();
                if (zI2 || objT4 == jy1Var) {
                    objT4 = new pn6(hpcVar2, (byte) 26);
                    uu5Var2.t0(objT4);
                }
                hpcVar = hpcVar2;
                z2 = z;
                ktc.c(str, null, null, et5Var, (gt5) objT4, null, 0L, 0L, uu5Var, 384, 226);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
        } else {
            z2 = z;
            uu5Var2.b0();
        }
        final hpc hpcVar3 = hpcVar;
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z2, i) { // from class: dpc
                public final /* synthetic */ boolean t;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    e9e.d(this.q, this.t, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final tmb e(jv3 jv3Var) {
        jv3Var.getClass();
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar != null) {
            return tmbVar;
        }
        w46.p("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ", r1d.a(jv3Var.getClass()));
        return null;
    }

    public static final cb7 f(yp4 yp4Var) {
        yp4Var.getClass();
        cb7 cb7Var = yp4Var instanceof cb7 ? (cb7) yp4Var : null;
        if (cb7Var != null) {
            return cb7Var;
        }
        w46.p("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ", r1d.a(yp4Var.getClass()));
        return null;
    }

    public static void g(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            vbd.j(i3, cg5.s(i, i2, "startIndex: ", ", endIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ds.i(bjb.i(i, i2, "startIndex: ", " > endIndex: "));
        }
    }

    public static void h(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            vbd.j(i3, cg5.s(i, i2, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ds.i(bjb.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
      (r0v0 int) from 0x0007: SWITCH (r0v0 int)
     case -1811142716: goto B:96:0x0104
     case -1811142715: goto B:92:0x00f9
     case -1811142714: goto B:88:0x00ee
     case -1811142713: goto B:84:0x00e3
     case -1811142712: goto B:80:0x00d8
     case -1811142711: goto B:76:0x00cd
     case -1811142710: goto B:72:0x00c2
     case -1811142709: goto B:68:0x00b7
     case -1811142708: goto B:64:0x00ac
     case -1811142707: goto B:60:0x00a1
     default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
      (r0v0 int) from 0x000a: SWITCH (r0v0 int)
     case -1811142685: goto B:56:0x0096
     case -1811142684: goto B:52:0x008b
     case -1811142683: goto B:48:0x0080
     default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
      (r0v0 int) from 0x000d: SWITCH (r0v0 int)
     case 80123371: goto B:44:0x0075
     case 80123372: goto B:40:0x006a
     case 80123373: goto B:36:0x005f
     case 80123374: goto B:32:0x0054
     case 80123375: goto B:28:0x0049
     case 80123376: goto B:24:0x003e
     case 80123377: goto B:20:0x0033
     case 80123378: goto B:16:0x0028
     case 80123379: goto B:12:0x001d
     case 80123380: goto B:8:0x0012
     default: goto B:331:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String i(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "kotlin.Double.Companion";
            case "java.lang.Integer":
                return "kotlin.Int";
            case "java.lang.Cloneable":
                return "kotlin.Cloneable";
            case "java.lang.annotation.Annotation":
                return "kotlin.Annotation";
            case "java.lang.Comparable":
                return "kotlin.Comparable";
            case "java.util.Map":
                return "kotlin.collections.Map";
            case "java.util.Set":
                return "kotlin.collections.Set";
            case "double":
                return "kotlin.Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "kotlin.Byte.Companion";
            case "java.lang.CharSequence":
                return "kotlin.CharSequence";
            case "java.util.Collection":
                return "kotlin.collections.Collection";
            case "java.lang.Float":
                return "kotlin.Float";
            case "java.lang.Short":
                return "kotlin.Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "kotlin.Char.Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "kotlin.Long.Companion";
            case "java.util.Map$Entry":
                return "kotlin.collections.Map.Entry";
            case "int":
                return "kotlin.Int";
            case "byte":
                return "kotlin.Byte";
            case "char":
                return "kotlin.Char";
            case "long":
                return "kotlin.Long";
            case "boolean":
                return "kotlin.Boolean";
            case "java.util.List":
                return "kotlin.collections.List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "kotlin.Short.Companion";
            case "float":
                return "kotlin.Float";
            case "short":
                return "kotlin.Short";
            case "java.lang.Character":
                return "kotlin.Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "kotlin.Enum.Companion";
            case "java.lang.Boolean":
                return "kotlin.Boolean";
            case "java.lang.Byte":
                return "kotlin.Byte";
            case "java.lang.Enum":
                return "kotlin.Enum";
            case "java.lang.Long":
                return "kotlin.Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "kotlin.Float.Companion";
            case "java.util.Iterator":
                return "kotlin.collections.Iterator";
            case "java.util.ListIterator":
                return "kotlin.collections.ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "kotlin.String.Companion";
            case "java.lang.Double":
                return "kotlin.Double";
            case "java.lang.Number":
                return "kotlin.Number";
            case "java.lang.Object":
                return "kotlin.Any";
            case "java.lang.String":
                return "kotlin.String";
            case "java.lang.Iterable":
                return "kotlin.collections.Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "kotlin.Boolean.Companion";
            case "java.lang.Throwable":
                return "kotlin.Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "kotlin.Int.Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static mak j(uu5 uu5Var) {
        View view = (View) uu5Var.k(st.f);
        mak makVarP = p(view);
        boolean zI = uu5Var.i(makVarP) | uu5Var.i(view);
        Object objT = uu5Var.T();
        if (zI || objT == a13.a) {
            objT = new i2b(makVarP, view, (byte) 20);
            uu5Var.t0(objT);
        }
        jn4.c(makVarP, (gt5) objT, uu5Var);
        return makVarP;
    }

    public static final File k(Context context, String str) {
        context.getClass();
        str.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static il4 l(String str) {
        yxi yxiVarValueOf;
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong("lastRefreshTime", -1L);
            Long lValueOf = Long.valueOf(jOptLong);
            if (jOptLong == -1) {
                lValueOf = null;
            }
            Date date = lValueOf != null ? new Date(lValueOf.longValue()) : null;
            long jOptLong2 = jSONObject.optLong("requestDate", -1L);
            Long lValueOf2 = Long.valueOf(jOptLong2);
            if (jOptLong2 == -1) {
                lValueOf2 = null;
            }
            Date date2 = lValueOf2 != null ? new Date(lValueOf2.longValue()) : null;
            if (jSONObject.has("verificationResult")) {
                String string = jSONObject.getString("verificationResult");
                string.getClass();
                yxiVarValueOf = yxi.valueOf(string);
            } else {
                yxiVarValueOf = yxi.NOT_REQUESTED;
            }
            yxi yxiVar = yxiVarValueOf;
            String string2 = jSONObject.getString("eTag");
            string2.getClass();
            return new il4(new jl4(string2, date), jSONObject.getInt("responseCode"), date2, yxiVar, jSONObject.optBoolean("isLoadShedderResponse", false), jSONObject.optBoolean("isFallbackURL", false), jSONObject.getLong("payloadChecksum"));
        } catch (IllegalArgumentException | JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static rc5 m(String str) {
        if (xcg.X0(str)) {
            return new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047);
        }
        ti2 ti2Var = null;
        u47 u47Var = null;
        u47 u47Var2 = null;
        v2 v2VarK0 = dvf.t;
        v2 v2VarK1 = v2VarK0;
        v2 v2VarK2 = v2VarK1;
        v2 v2VarK3 = v2VarK2;
        v2 v2VarK4 = v2VarK3;
        v2 v2VarK5 = v2VarK4;
        for (String str2 : xcg.m1(str, new String[]{"|"}, 6)) {
            int iT0 = xcg.T0(str2, '=', 0, 6);
            if (iT0 >= 0) {
                String strSubstring = str2.substring(0, iT0);
                String strSubstring2 = str2.substring(iT0 + 1);
                switch (strSubstring.hashCode()) {
                    case -938102371:
                        if (strSubstring.equals("rating")) {
                            List listM1 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            if (listM1.size() == 2) {
                                Float fQ0 = ddg.q0((String) listM1.get(0));
                                Float fQ1 = ddg.q0((String) listM1.get(1));
                                if (fQ0 != null && fQ1 != null) {
                                    ti2Var = new ti2(fQ0.floatValue(), fQ1.floatValue());
                                }
                            }
                        }
                        break;
                    case -547571550:
                        if (strSubstring.equals("providers")) {
                            List listM2 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            ArrayList arrayList = new ArrayList();
                            Iterator it = listM2.iterator();
                            while (it.hasNext()) {
                                Integer numH0 = edg.H0((String) it.next());
                                if (numH0 != null) {
                                    arrayList.add(numH0);
                                }
                            }
                            v2VarK5 = ayc.k0(arrayList);
                        }
                        break;
                    case 3704893:
                        if (strSubstring.equals("year")) {
                            List listM3 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            if (listM3.size() == 2) {
                                Integer numH1 = edg.H0((String) listM3.get(0));
                                Integer numH2 = edg.H0((String) listM3.get(1));
                                if (numH1 != null && numH2 != null) {
                                    u47Var = new u47(numH1.intValue(), numH2.intValue(), 1);
                                }
                            }
                        }
                        break;
                    case 1318692896:
                        if (strSubstring.equals("statuses")) {
                            List listM4 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : listM4) {
                                if (!xcg.X0((String) obj)) {
                                    arrayList2.add(obj);
                                }
                            }
                            v2VarK3 = ayc.k0(arrayList2);
                        }
                        break;
                    case 1352637108:
                        if (strSubstring.equals("countries")) {
                            List listM5 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : listM5) {
                                if (!xcg.X0((String) obj2)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            v2VarK1 = ayc.k0(arrayList3);
                        }
                        break;
                    case 1494565625:
                        if (strSubstring.equals("certifications")) {
                            List listM6 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : listM6) {
                                if (!xcg.X0((String) obj3)) {
                                    arrayList4.add(obj3);
                                }
                            }
                            v2VarK2 = ayc.k0(arrayList4);
                        }
                        break;
                    case 1518327835:
                        if (strSubstring.equals("languages")) {
                            List listM7 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj4 : listM7) {
                                if (!xcg.X0((String) obj4)) {
                                    arrayList5.add(obj4);
                                }
                            }
                            v2VarK0 = ayc.k0(arrayList5);
                        }
                        break;
                    case 1550962648:
                        if (strSubstring.equals("runtime")) {
                            List listM8 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            if (listM8.size() == 2) {
                                Integer numH3 = edg.H0((String) listM8.get(0));
                                Integer numH4 = edg.H0((String) listM8.get(1));
                                if (numH3 != null && numH4 != null) {
                                    u47Var2 = new u47(numH3.intValue(), numH4.intValue(), 1);
                                }
                            }
                        }
                        break;
                    case 1606758206:
                        if (strSubstring.equals("episodeTypes")) {
                            List listM9 = xcg.m1(strSubstring2, new String[]{","}, 6);
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj5 : listM9) {
                                if (!xcg.X0((String) obj5)) {
                                    arrayList6.add(obj5);
                                }
                            }
                            v2VarK4 = ayc.k0(arrayList6);
                        }
                        break;
                }
            }
        }
        return new rc5(null, null, ti2Var, u47Var, u47Var2, v2VarK0, v2VarK1, v2VarK2, v2VarK3, v2VarK4, v2VarK5, 3);
    }

    public static h60 n(Status status) {
        return status.u != null ? new pad(status) : new h60(status);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object o(bjd bjdVar, ja3 ja3Var) {
        cjd cjdVar;
        if (ja3Var instanceof cjd) {
            cjdVar = (cjd) ja3Var;
            int i = cjdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjdVar.x = i - Integer.MIN_VALUE;
            } else {
                cjdVar = new cjd(ja3Var);
            }
        } else {
            cjdVar = new cjd(ja3Var);
        }
        Object objQ = cjdVar.w;
        int i2 = cjdVar.x;
        if (i2 == 0) {
            d26.N(objQ);
            cjdVar.v = bjdVar;
            cjdVar.x = 1;
            objQ = q(bjdVar);
            Object obj = jc3.q;
            if (objQ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bjdVar = cjdVar.v;
            d26.N(objQ);
        }
        if (((Number) objQ).intValue() == 0) {
            return new Long(-1L);
        }
        jjd jjdVarF0 = bjdVar.f0("SELECT last_insert_rowid()");
        try {
            jjdVarF0.Z();
            Long l = new Long(jjdVarF0.getLong(0));
            bv3.l(jjdVarF0, null);
            return l;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static mak p(View view) {
        mak makVar;
        WeakHashMap weakHashMap = mak.w;
        synchronized (weakHashMap) {
            Object makVar2 = weakHashMap.get(view);
            if (makVar2 == null) {
                makVar2 = new mak(view);
                weakHashMap.put(view, makVar2);
            }
            makVar = (mak) makVar2;
        }
        return makVar;
    }

    public static final Integer q(bjd bjdVar) {
        jjd jjdVarF0 = bjdVar.f0("SELECT changes()");
        try {
            jjdVarF0.Z();
            Integer num = new Integer((int) jjdVarF0.getLong(0));
            bv3.l(jjdVarF0, null);
            return num;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static final ri2 r(pzi pziVar) {
        ri2 ri2Var;
        pziVar.getClass();
        synchronized (c) {
            ri2Var = (ri2) pziVar.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (ri2Var == null) {
                yb3 yb3Var = ip4.q;
                try {
                    ay3 ay3Var = xc4.a;
                    yb3Var = ji8.a.x;
                } catch (IllegalStateException | zca unused) {
                }
                ri2 ri2Var2 = new ri2(yb3Var.O(jn4.q()));
                pziVar.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", ri2Var2);
                ri2Var = ri2Var2;
            }
        }
        return ri2Var;
    }

    public static sr9 s(sr9 sr9Var, q86 q86Var, j96 j96Var, Object obj) {
        u96.a.getClass();
        sr9Var.getClass();
        sr9 sr9VarK = sr9Var.K(os7.q).K(new fki(q86Var, j96Var, obj, t96.b));
        return j96Var == i96.a ? ick.a0(sr9VarK, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575).K(ip5.q) : sr9VarK;
    }

    public static boolean t() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean u(Context context) {
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            d = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            pv.d().a("No perf logcat meta data found " + e.getMessage());
            return false;
        }
    }

    public static c9e v(ut5 ut5Var) {
        c9e c9eVar = new c9e();
        c9eVar.u = ayc.t(c9eVar, c9eVar, ut5Var);
        return c9eVar;
    }

    public static final long w(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : wl2.c(wl2.d(j) * f, j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object x(ze zeVar, wv0 wv0Var, jk3 jk3Var, la3 la3Var) {
        tja tjaVar;
        String strB;
        if (la3Var instanceof tja) {
            tjaVar = (tja) la3Var;
            int i = tjaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tjaVar.x = i - Integer.MIN_VALUE;
            } else {
                tjaVar = new tja(la3Var);
            }
        } else {
            tjaVar = new tja(la3Var);
        }
        Object objM0 = tjaVar.w;
        int i2 = tjaVar.x;
        String str = null;
        if (i2 == 0) {
            d26.N(objM0);
            Integer num = zeVar.m;
            if (num == null) {
                return zeVar.e;
            }
            int iIntValue = num.intValue();
            wh9 wh9Var = zeVar.d() ? wh9.t : wh9.u;
            String strX = ul8.x(wv0Var, zeVar.d() ? zeVar.b : zeVar.j);
            tjaVar.v = zeVar;
            tjaVar.x = 1;
            qk3 qk3Var = (qk3) jk3Var;
            objM0 = leg.M0(tjaVar, new lk3(qk3Var, wh9Var, iIntValue, strX, null, (byte) 4), qk3Var.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zeVar = tjaVar.v;
            d26.N(objM0);
        }
        rk3 rk3Var = (rk3) objM0;
        if (rk3Var != null && (strB = rk3Var.b()) != null && strB.length() > 0) {
            str = strB;
        }
        return str == null ? zeVar.e : str;
    }

    public static px6 y(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zE0 = edg.E0(str, "HTTP/1.", false);
        dgc dgcVar = dgc.u;
        dgc dgcVar2 = dgc.v;
        if (zE0) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                dgcVar = dgcVar2;
            }
        } else if (edg.E0(str, "ICY ", false)) {
            i = 4;
        } else {
            if (!edg.E0(str, "SOURCETABLE ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 12;
            dgcVar = dgcVar2;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        Integer numG0 = edg.G0(10, str.substring(i, i2));
        if (numG0 == null) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int iIntValue = numG0.intValue();
        if (str.length() <= i2) {
            strSubstring = "";
        } else {
            if (str.charAt(i2) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            strSubstring = str.substring(i + 4);
        }
        return new px6(dgcVar, iIntValue, strSubstring);
    }

    public static final Object z(scb scbVar, egc egcVar) {
        egcVar.getClass();
        Object objB = scbVar.get(egcVar);
        if (objB == null) {
            objB = egcVar.b();
        }
        return ((nwi) objB).a(scbVar);
    }
}
