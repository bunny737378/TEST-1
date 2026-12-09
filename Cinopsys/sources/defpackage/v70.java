package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.cinopsys.movieshows.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class v70 implements rw2 {
    public Object q;
    public Object t;
    public Object u;
    public Object v;
    public Object w;
    public Object x;

    public v70(Context context) {
        this.q = context.getApplicationContext();
        this.t = iv6.f;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = new v25();
    }

    public static boolean h(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static List i(List list, wh9 wh9Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((u09) obj).b().j() == wh9Var) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((u09) obj2).b().b());
        }
        return ql2.y1(ql2.C1(arrayList2));
    }

    public static ColorStateList o(Context context, int i) {
        int iC = q7h.c(context, R.attr.colorControlHighlight);
        int iB = q7h.b(context, R.attr.colorButtonNormal);
        int[] iArr = q7h.b;
        int[] iArr2 = q7h.d;
        int iF = ln2.f(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, q7h.c, q7h.f}, new int[]{iB, iF, ln2.f(iC, i), i});
    }

    public static LinkedHashMap p(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((u09) obj).b().j() == wh9.w) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            u09 u09Var = (u09) obj2;
            Integer numQ = u09Var.b().q();
            k3b k3bVar = null;
            if (numQ != null) {
                int iIntValue = numQ.intValue();
                Integer numE = u09Var.b().e();
                if (numE != null) {
                    k3bVar = new k3b(u09Var.b().b(), lra.n(iIntValue, numE.intValue(), u09Var.b().b(), ":", ":"));
                }
            }
            if (k3bVar != null) {
                arrayList2.add(k3bVar);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            k3b k3bVar2 = (k3b) obj3;
            String str = (String) k3bVar2.q;
            Object objU = linkedHashMap.get(str);
            if (objU == null) {
                objU = cg5.u(str, linkedHashMap);
            }
            ((List) objU).add((String) k3bVar2.t);
        }
        return linkedHashMap;
    }

    public static LayerDrawable s(hbd hbdVar, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = hbdVar.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = hbdVar.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void u(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterF;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = w70.b;
        }
        PorterDuff.Mode mode2 = w70.b;
        synchronized (w70.class) {
            porterDuffColorFilterF = hbd.f(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterF);
    }

    @Override // defpackage.rw2
    public final Object a(Class cls) {
        if (!((Set) this.q).contains(plc.a(cls))) {
            vbd.l(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object objA = ((rw2) this.x).a(cls);
        if (!cls.equals(zgc.class)) {
            return objA;
        }
        return new wbd();
    }

    @Override // defpackage.rw2
    public final Set b(plc plcVar) {
        if (((Set) this.v).contains(plcVar)) {
            return ((rw2) this.x).b(plcVar);
        }
        vbd.l(plcVar, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // defpackage.rw2
    public final hgc c(Class cls) {
        return f(plc.a(cls));
    }

    @Override // defpackage.rw2
    public final hgc d(plc plcVar) {
        if (((Set) this.w).contains(plcVar)) {
            return ((rw2) this.x).d(plcVar);
        }
        vbd.l(plcVar, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    @Override // defpackage.rw2
    public final wra e(plc plcVar) {
        if (((Set) this.u).contains(plcVar)) {
            return ((rw2) this.x).e(plcVar);
        }
        vbd.l(plcVar, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // defpackage.rw2
    public final hgc f(plc plcVar) {
        if (((Set) this.t).contains(plcVar)) {
            return ((rw2) this.x).f(plcVar);
        }
        vbd.l(plcVar, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // defpackage.rw2
    public final Object g(plc plcVar) {
        if (((Set) this.q).contains(plcVar)) {
            return ((rw2) this.x).g(plcVar);
        }
        vbd.l(plcVar, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final bzc j() {
        qy2 qy2Var;
        Context context = (Context) this.q;
        iv6 iv6VarA = iv6.a((iv6) this.t, new x25(i53.Q(((v25) this.x).a)), 8191);
        cvg cvgVar = new cvg(new my5((byte) 20));
        cvg cvgVar2 = (cvg) this.u;
        if (cvgVar2 == null) {
            cvgVar2 = new cvg(new bf0(this, (byte) 23));
        }
        cvg cvgVar3 = (cvg) this.v;
        if (cvgVar3 == null) {
            cvgVar3 = new cvg(new my5((byte) 21));
        }
        qy2 qy2Var2 = (qy2) this.w;
        if (qy2Var2 == null) {
            mp4 mp4Var = mp4.q;
            qy2Var = new qy2(mp4Var, mp4Var, mp4Var, mp4Var, mp4Var);
        } else {
            qy2Var = qy2Var2;
        }
        return new bzc(new yyc(context, iv6VarA, cvgVar, cvgVar2, cvgVar3, qy2Var));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:1: B:20:0x007f->B:50:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:20:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.util.List r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v70.k(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x011f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:30:0x00c0->B:54:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:1: B:24:0x0098->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:2: B:43:0x0119->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[LOOP:3: B:37:0x00f0->B:66:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(dlc dlcVar, List list, la3 la3Var) {
        r09 r09Var;
        List listI;
        List listI2;
        dlc dlcVar2;
        Iterator it;
        List list2;
        List list3;
        dlc dlcVar3;
        Iterator it2;
        List list4;
        List list5;
        Iterator it3;
        List list6;
        ate ateVar;
        List list7;
        mv9 mv9Var;
        Iterator it4;
        List list8;
        wh9 wh9Var;
        List list9;
        wh9 wh9Var2;
        ok2 ok2Var = (ok2) this.w;
        if (la3Var instanceof r09) {
            r09Var = (r09) la3Var;
            int i = r09Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                r09Var.B = i - Integer.MIN_VALUE;
            } else {
                r09Var = new r09(this, la3Var);
            }
        } else {
            r09Var = new r09(this, la3Var);
        }
        Object obj = r09Var.z;
        int i2 = r09Var.B;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                it = r09Var.y;
                List list10 = r09Var.x;
                list2 = r09Var.w;
                dlc dlcVar4 = r09Var.v;
                d26.N(obj);
                list3 = list10;
                dlcVar2 = dlcVar4;
                while (it.hasNext()) {
                    list6 = (List) it.next();
                    ateVar = (ate) this.q;
                    r09Var.v = dlcVar2;
                    r09Var.w = list2;
                    r09Var.x = list3;
                    r09Var.y = it;
                    r09Var.B = 1;
                    if (ateVar.w(list6, r09Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                it3 = ql2.D0(list3, 900).iterator();
            } else if (i2 != 2) {
                if (i2 == 3) {
                    it2 = r09Var.y;
                    List list11 = r09Var.x;
                    list4 = r09Var.w;
                    dlc dlcVar5 = r09Var.v;
                    d26.N(obj);
                    list5 = list11;
                    dlcVar3 = dlcVar5;
                    while (it2.hasNext()) {
                        list8 = (List) it2.next();
                        wh9Var = wh9.u;
                        r09Var.v = dlcVar3;
                        r09Var.w = list4;
                        r09Var.x = list5;
                        r09Var.y = it2;
                        r09Var.B = 3;
                        if (ok2Var.c(list8, wh9Var, r09Var) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    it4 = ql2.D0(list5, 900).iterator();
                } else {
                    if (i2 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it4 = r09Var.y;
                    List list12 = r09Var.x;
                    list4 = r09Var.w;
                    dlc dlcVar6 = r09Var.v;
                    d26.N(obj);
                    list5 = list12;
                    dlcVar3 = dlcVar6;
                }
                while (it4.hasNext()) {
                    list9 = (List) it4.next();
                    wh9Var2 = wh9.t;
                    r09Var.v = dlcVar3;
                    r09Var.w = list4;
                    r09Var.x = list5;
                    r09Var.y = it4;
                    r09Var.B = 4;
                    if (ok2Var.c(list9, wh9Var2, r09Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                dlcVar = dlcVar3;
                listI2 = list5;
                listI = list4;
            } else {
                it3 = r09Var.y;
                List list13 = r09Var.x;
                list2 = r09Var.w;
                dlc dlcVar7 = r09Var.v;
                d26.N(obj);
                list3 = list13;
                dlcVar2 = dlcVar7;
            }
            while (it3.hasNext()) {
                list7 = (List) it3.next();
                mv9Var = (mv9) this.v;
                r09Var.v = dlcVar2;
                r09Var.w = list2;
                r09Var.x = list3;
                r09Var.y = it3;
                r09Var.B = 2;
                if (mv9Var.n(list7, r09Var) == jc3Var) {
                    return jc3Var;
                }
            }
            dlcVar = dlcVar2;
            listI2 = list3;
            listI = list2;
        } else {
            d26.N(obj);
            listI = i(list, wh9.u);
            listI2 = i(list, wh9.t);
            int iOrdinal = dlcVar.ordinal();
            if (iOrdinal == 0) {
                dlcVar2 = dlcVar;
                it = ql2.D0(listI, 900).iterator();
                list2 = listI;
                list3 = listI2;
                while (it.hasNext()) {
                    list6 = (List) it.next();
                    ateVar = (ate) this.q;
                    r09Var.v = dlcVar2;
                    r09Var.w = list2;
                    r09Var.x = list3;
                    r09Var.y = it;
                    r09Var.B = 1;
                    if (ateVar.w(list6, r09Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                it3 = ql2.D0(list3, 900).iterator();
                while (it3.hasNext()) {
                    list7 = (List) it3.next();
                    mv9Var = (mv9) this.v;
                    r09Var.v = dlcVar2;
                    r09Var.w = list2;
                    r09Var.x = list3;
                    r09Var.y = it3;
                    r09Var.B = 2;
                    if (mv9Var.n(list7, r09Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                dlcVar = dlcVar2;
                listI2 = list3;
                listI = list2;
            } else if (iOrdinal == 2) {
                dlcVar3 = dlcVar;
                it2 = ql2.D0(listI, 900).iterator();
                list4 = listI;
                list5 = listI2;
                while (it2.hasNext()) {
                    list8 = (List) it2.next();
                    wh9Var = wh9.u;
                    r09Var.v = dlcVar3;
                    r09Var.w = list4;
                    r09Var.x = list5;
                    r09Var.y = it2;
                    r09Var.B = 3;
                    if (ok2Var.c(list8, wh9Var, r09Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                it4 = ql2.D0(list5, 900).iterator();
                while (it4.hasNext()) {
                    list9 = (List) it4.next();
                    wh9Var2 = wh9.t;
                    r09Var.v = dlcVar3;
                    r09Var.w = list4;
                    r09Var.x = list5;
                    r09Var.y = it4;
                    r09Var.B = 4;
                    if (ok2Var.c(list9, wh9Var2, r09Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                dlcVar = dlcVar3;
                listI2 = list5;
                listI = list4;
            }
        }
        ((rza) this.x).b(dlcVar, wv0.w, ql2.f1(listI, listI2));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:1: B:26:0x00a5->B:69:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object m(List list, la3 la3Var) {
        s09 s09Var;
        List listI;
        List listI2;
        Iterator it;
        List list2;
        Iterator it2;
        List list3;
        Iterator it3;
        List list4;
        mv9 mv9Var;
        u09 u09Var;
        Integer numQ;
        int iOrdinal;
        ja3 ja3Var;
        rud rudVar;
        String strB;
        int iIntValue;
        List list5 = list;
        if (la3Var instanceof s09) {
            s09Var = (s09) la3Var;
            int i = s09Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                s09Var.B = i - Integer.MIN_VALUE;
            } else {
                s09Var = new s09(this, la3Var);
            }
        } else {
            s09Var = new s09(this, la3Var);
        }
        Object obj = s09Var.z;
        int i2 = s09Var.B;
        byte b = 2;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                Iterator it4 = s09Var.y;
                listI2 = s09Var.x;
                List list6 = s09Var.w;
                List list7 = s09Var.v;
                d26.N(obj);
                listI = list6;
                it = it4;
                list5 = list7;
            } else if (i2 == 2) {
                it2 = s09Var.y;
                listI2 = s09Var.x;
                list3 = s09Var.w;
                list2 = s09Var.v;
                d26.N(obj);
                while (it2.hasNext()) {
                    list4 = (List) it2.next();
                    mv9Var = (mv9) this.v;
                    s09Var.v = list2;
                    s09Var.w = list3;
                    s09Var.x = listI2;
                    s09Var.y = it2;
                    s09Var.B = 2;
                    if (mv9Var.m(list4, s09Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                it3 = list2.iterator();
            } else {
                if (i2 != 3 && i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it3 = s09Var.y;
                listI2 = s09Var.x;
                list3 = s09Var.w;
                d26.N(obj);
            }
            while (it3.hasNext()) {
                u09Var = (u09) it3.next();
                numQ = u09Var.b().q();
                Integer numE = u09Var.b().e();
                iOrdinal = u09Var.b().j().ordinal();
                ja3Var = null;
                if (iOrdinal != 2) {
                    if (iOrdinal == 3 && numQ != null && numE != null) {
                        wu4 wu4Var = (wu4) this.u;
                        String strB2 = u09Var.b().b();
                        int iIntValue2 = numQ.intValue();
                        int iIntValue3 = numE.intValue();
                        s09Var.v = null;
                        s09Var.w = list3;
                        s09Var.x = listI2;
                        s09Var.y = it3;
                        s09Var.B = 4;
                        if (leg.M0(s09Var, new ju4(strB2, iIntValue2, iIntValue3, ja3Var, (byte) 0), wu4Var.a, false, true) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else if (numQ != null) {
                    rudVar = (rud) this.t;
                    strB = u09Var.b().b();
                    iIntValue = numQ.intValue();
                    s09Var.v = null;
                    s09Var.w = list3;
                    s09Var.x = listI2;
                    s09Var.y = it3;
                    s09Var.B = 3;
                    if (leg.M0(s09Var, new hu4(strB, iIntValue, ja3Var, b), rudVar.a, false, true) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    continue;
                }
            }
            ((rza) this.x).b(dlc.t, wv0.w, ql2.f1(list3, listI2));
            return woi.a;
        }
        d26.N(obj);
        listI = i(list5, wh9.u);
        listI2 = i(list5, wh9.t);
        it = ql2.D0(listI, 900).iterator();
        while (it.hasNext()) {
            List list8 = (List) it.next();
            ate ateVar = (ate) this.q;
            s09Var.v = list5;
            s09Var.w = listI;
            s09Var.x = listI2;
            s09Var.y = it;
            s09Var.B = 1;
            if (ateVar.v(list8, s09Var) == jc3Var) {
                return jc3Var;
            }
        }
        list2 = list5;
        it2 = ql2.D0(listI2, 900).iterator();
        list3 = listI;
        while (it2.hasNext()) {
            list4 = (List) it2.next();
            mv9Var = (mv9) this.v;
            s09Var.v = list2;
            s09Var.w = list3;
            s09Var.x = listI2;
            s09Var.y = it2;
            s09Var.B = 2;
            if (mv9Var.m(list4, s09Var) == jc3Var) {
                return jc3Var;
            }
        }
        it3 = list2.iterator();
        while (it3.hasNext()) {
            u09Var = (u09) it3.next();
            numQ = u09Var.b().q();
            Integer numE2 = u09Var.b().e();
            iOrdinal = u09Var.b().j().ordinal();
            ja3Var = null;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    continue;
                }
            } else if (numQ != null) {
                rudVar = (rud) this.t;
                strB = u09Var.b().b();
                iIntValue = numQ.intValue();
                s09Var.v = null;
                s09Var.w = list3;
                s09Var.x = listI2;
                s09Var.y = it3;
                s09Var.B = 3;
                if (leg.M0(s09Var, new hu4(strB, iIntValue, ja3Var, b), rudVar.a, false, true) == jc3Var) {
                    return jc3Var;
                }
            } else {
                continue;
            }
        }
        ((rza) this.x).b(dlc.t, wv0.w, ql2.f1(list3, listI2));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:18:0x0073->B:39:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:18:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(java.util.List r9, defpackage.la3 r10) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v70.n(java.util.List, la3):java.lang.Object");
    }

    public final wra q(Class cls) {
        return e(plc.a(cls));
    }

    public final List r() {
        o1d o1dVar = new o1d();
        o1dVar.q = mp4.q;
        f64 f64Var = (f64) this.t;
        os osVar = new os(o1dVar, (byte) 3);
        synchronized (f64Var) {
            File fileE = ((lo4) f64Var.t).e((String) f64Var.u);
            if (!fileE.exists() || fileE.length() == 0) {
                osVar.j(sp4.a);
            } else {
                ((lo4) f64Var.t).f((String) f64Var.u, new or4(osVar, (byte) 5));
            }
        }
        return (List) o1dVar.q;
    }

    public final ColorStateList t(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return rpe.N(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return rpe.N(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return o(context, q7h.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return o(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return o(context, q7h.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return rpe.N(context, R.color.abc_tint_spinner);
            }
            if (h((int[]) this.t, i)) {
                return q7h.d(context, R.attr.colorControlNormal);
            }
            if (h((int[]) this.w, i)) {
                return rpe.N(context, R.color.abc_tint_default);
            }
            if (h((int[]) this.x, i)) {
                return rpe.N(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return rpe.N(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = q7h.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = q7h.b;
            iArr2[0] = q7h.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = q7h.e;
            iArr2[1] = q7h.c(context, R.attr.colorControlActivated);
            iArr[2] = q7h.f;
            iArr2[2] = q7h.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = q7h.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = q7h.e;
            iArr2[1] = q7h.c(context, R.attr.colorControlActivated);
            iArr[2] = q7h.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void v(da3 da3Var) {
        z37 z37Var = (z37) this.q;
        ef8 ef8Var = z37Var.h;
        byte b = 7;
        byte b2 = 16;
        byte b3 = 2;
        byte b4 = 3;
        byte b5 = 1;
        ja3 ja3Var = null;
        if (!z37Var.j) {
            z37Var.j = true;
            i53.A(z37Var.c, null, null, new oy0((Object) di5.b(new ba0(z37Var.a, b), new wi(ja3Var, (Object) z37Var, (byte) 5)), (Object) jn4.D(z37Var.d.a.a, new String[]{"sync_queue"}, new tse(b3, ja3Var, b2)), (Object) z37Var, ja3Var, (byte) 15), 3);
        }
        x7k x7kVar = (x7k) this.t;
        ef8 ef8Var2 = x7kVar.e;
        da3 da3Var2 = x7kVar.b;
        byte b6 = 0;
        if (!x7kVar.f) {
            x7kVar.f = true;
            i53.A(da3Var2, null, null, new w7k(x7kVar, ja3Var, b6), 3);
            i53.A(da3Var2, null, null, new w7k(x7kVar, ja3Var, b5), 3);
        }
        ig7 ig7Var = (ig7) this.u;
        i53.A(ig7Var.b, null, null, new ij0(ig7Var, ja3Var, b4), 3);
        w62 w62Var = (w62) this.v;
        w62Var.getClass();
        if (!w62Var.g) {
            w62Var.g = true;
            o72 o72Var = w62Var.c;
            o72Var.getClass();
            ual.Q(new kh5(leg.a0(new c83(o72Var.d, o72Var.b, new mo3(b4, ja3Var, b4), b5)), new dc1(b5, ja3Var, w62Var, da3Var), b3), da3Var);
        }
        m62 m62Var = (m62) this.w;
        m62Var.getClass();
        o72 o72Var2 = m62Var.c;
        ual.Q(new kh5(o72Var2.c, new j62(m62Var, ja3Var, b6), b3), da3Var);
        ual.Q(new kh5(o72Var2.d, new p6(m62Var, ja3Var, (byte) 10), b3), da3Var);
        ual.Q(new kh5(new i62(di5.b(new ba0(m62Var.a, b), new wi(ja3Var, m62Var, b5)), b6), new j62(m62Var, ja3Var, b5), b3), da3Var);
        i53.A(da3Var, null, null, new k62(m62Var, ja3Var, b6), 3);
        uy0 uy0Var = (uy0) this.x;
        uy0Var.getClass();
        ual.Q(new kh5(qt.p(new ry0(new ba1(uy0Var.a.b, b2), b6), 5000L), new oy0(b6, ja3Var, uy0Var, wv0.v), b3), da3Var);
        ual.Q(new kh5(qt.p(new ry0(new ba1(uy0Var.b.b, b2), b5), 5000L), new oy0(b6, ja3Var, uy0Var, wv0.x), b3), da3Var);
    }

    public v70(x06 x06Var) {
        this.q = x06Var;
    }

    public v70(pe8 pe8Var, f64 f64Var, m64 m64Var, vv0 vv0Var, sc4 sc4Var) {
        this.q = pe8Var;
        this.t = f64Var;
        this.u = m64Var;
        this.v = vv0Var;
        this.w = sc4Var;
        this.x = new AtomicBoolean(false);
    }
}
