package defpackage;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.cinopsys.movieshows.R;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class kd extends ojg implements ut5 {
    public Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(fx4 fx4Var, hx4 hx4Var, zwh zwhVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 16;
        this.y = fx4Var;
        this.A = hx4Var;
        this.B = zwhVar;
        this.z = str;
    }

    private final Object A(Object obj) {
        Object acdVar;
        String str = (String) this.z;
        usb usbVar = (usb) this.B;
        boolean z = this.x;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        try {
            if (!z) {
                d26.N(obj);
                if (str == null || xcg.X0(str)) {
                    usbVar.setValue(null);
                    return woiVar;
                }
                Context context = (Context) this.y;
                this.B = null;
                this.A = usbVar;
                this.x = true;
                ef8 ef8Var = xb6.a;
                obj = i53.T(xc4.a, new n93((byte) 24, ja3Var, context, str), this);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                usbVar = (usb) this.A;
                d26.N(obj);
            }
            usbVar.setValue(obj);
            acdVar = woiVar;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Throwable thA = dcd.a(acdVar);
        if (thA != null) {
            ef8 ef8Var2 = xb6.a;
            leg.X0(ef8Var2.a, thA, bjb.p("Row luminance failed for ", str), true);
        }
        return woiVar;
    }

    private final Object B(Object obj) throws Throwable {
        mt6 mt6Var;
        Context context = (Context) this.y;
        boolean z = this.x;
        if (z) {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt6Var = (mt6) this.z;
            try {
                d26.N(obj);
                context.unregisterReceiver(mt6Var);
                return obj;
            } catch (Throwable th) {
                th = th;
                context.unregisterReceiver(mt6Var);
                throw th;
            }
        }
        d26.N(obj);
        mt6 mt6Var2 = new mt6(new ik5((hc3) this.z, (z7) this.B, (byte) 8));
        context.registerReceiver(mt6Var2, mt6.c);
        try {
            mt6Var2.a(context);
            try {
                hr hrVar = (hr) this.A;
                this.z = mt6Var2;
                this.x = true;
                obj = hrVar.j(this);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
                mt6Var = mt6Var2;
                context.unregisterReceiver(mt6Var);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                mt6Var = mt6Var2;
                context.unregisterReceiver(mt6Var);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final Object C(Object obj) {
        j87 j87Var;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            j87Var = (j87) this.z;
            mi4 mi4Var = j87Var.b;
            Intent intent = (Intent) this.A;
            this.y = j87Var;
            this.x = true;
            obj = ((c46) mi4Var).l(intent, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j87Var = (j87) this.y;
            d26.N(obj);
        }
        j87Var.e((fng) this.B, ((Boolean) obj).booleanValue());
        return woi.a;
    }

    private final Object E(Object obj) {
        String string;
        kd kdVar;
        String string2;
        Resources resources = (Resources) this.y;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            e4a e4aVar = (e4a) this.B;
            zk4 zk4Var = a18.a;
            eq1 eq1Var = ((d18) e4aVar.getValue()).O;
            if (eq1Var == null) {
                return woiVar;
            }
            int i = eq1Var.d;
            int i2 = eq1Var.b;
            String str = eq1Var.c;
            int iOrdinal = eq1Var.a.ordinal();
            if (iOrdinal == 0) {
                string = i2 == 1 ? resources.getString(R.string.list_bulk_removed_one, new Integer(i2)) : resources.getString(R.string.list_bulk_removed_many, new Integer(i2));
            } else if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    if (i2 == 0 && i > 0) {
                        string2 = null;
                    } else if (i2 == 1) {
                        Integer num = new Integer(i2);
                        if (str == null) {
                            str = "";
                        }
                        string2 = resources.getString(R.string.list_bulk_added_one, num, str);
                    } else {
                        Integer num2 = new Integer(i2);
                        if (str == null) {
                            str = "";
                        }
                        string2 = resources.getString(R.string.list_bulk_added_many, num2, str);
                    }
                    Integer num3 = new Integer(i);
                    if (num3.intValue() <= 0) {
                        num3 = null;
                    }
                    string = ql2.R0(ze0.M0(new String[]{string2, num3 != null ? resources.getString(R.string.list_bulk_added_skipped, new Integer(num3.intValue())) : null}), " ", null, null, null, 62);
                } else {
                    if (iOrdinal != 3) {
                        qp3.c();
                        return null;
                    }
                    string = resources.getString(R.string.list_shared_write_failed);
                }
            } else if (i2 == 1) {
                Integer num4 = new Integer(i2);
                if (str == null) {
                    str = "";
                }
                string = resources.getString(R.string.list_bulk_moved_one, num4, str);
            } else {
                Integer num5 = new Integer(i2);
                if (str == null) {
                    str = "";
                }
                string = resources.getString(R.string.list_bulk_moved_many, num5, str);
            }
            String str2 = string;
            str2.getClass();
            cyf cyfVar = (cyf) this.z;
            this.x = true;
            kdVar = this;
            Object objB = cyf.b(cyfVar, str2, null, null, kdVar, 14);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            kdVar = this;
        }
        ((d28) kdVar.A).q(ax7.a);
        return woiVar;
    }

    private final Object F(Object obj) {
        ka4 ka4Var;
        Object objY;
        nu8 nu8Var = (nu8) this.A;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            String str = (String) this.z;
            String strValueOf = String.valueOf(nu8Var.a);
            String str2 = nu8Var.c;
            String str3 = nu8Var.b;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = str3;
            String str5 = nu8Var.d;
            String str6 = (str5 == null || xcg.X0(str5)) ? null : str5;
            Integer num = nu8Var.e;
            int iIntValue = num != null ? num.intValue() : 0;
            Integer num2 = nu8Var.f;
            String str7 = nu8Var.k;
            String str8 = str7 == null ? str : str7;
            Iterable iterable = nu8Var.m;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                if (!xcg.X0((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            ka4Var = new ka4(strValueOf, str2, str4, str6, "public", iIntValue, num2, str8, null, arrayList);
            if (!arrayList.isEmpty() || iIntValue <= 0) {
                return ka4Var;
            }
            qz8 qz8Var = (qz8) this.B;
            Long l = nu8Var.a;
            l.getClass();
            long jLongValue = l.longValue();
            this.y = ka4Var;
            this.x = true;
            objY = qz8Var.y(jLongValue, this);
            jc3 jc3Var = jc3.q;
            if (objY == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ka4 ka4Var2 = (ka4) this.y;
            d26.N(obj);
            ka4Var = ka4Var2;
            objY = obj;
        }
        return ka4.a(ka4Var, null, null, (List) objY, 511);
    }

    private final Object G(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            if (((Number) ((yz) this.y).d()).floatValue() < 1.0f) {
                ((s7g) this.A).c.add((String) this.z);
                yz yzVar = (yz) this.y;
                Float f = new Float(1.0f);
                b30 b30Var = (b30) ((et5) this.B).b();
                this.x = true;
                Object objA = yz.a(yzVar, f, b30Var, null, null, this, 12);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object H(Object obj) {
        ap9 ap9Var = (ap9) this.z;
        rm9 rm9Var = (rm9) this.y;
        boolean z = this.x;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        List list = (List) ((Map) this.A).get(rm9Var);
        h81 h81Var = new h81(ap9Var, (ym9) this.B, rm9Var, null);
        this.y = null;
        this.x = true;
        Set set = ap9.x;
        Enum enumA = ap9Var.a(list, h81Var, this);
        jc3 jc3Var = jc3.q;
        return enumA == jc3Var ? jc3Var : enumA;
    }

    private final Object z(Object obj) {
        c46 c46Var = (c46) this.z;
        al alVar = (al) this.B;
        hc3 hc3Var = (hc3) this.y;
        boolean z = this.x;
        woi woiVar = woi.a;
        try {
            if (!z) {
                d26.N(obj);
                this.y = hc3Var;
                this.x = true;
                obj = c46Var.k(this);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            String str = (String) obj;
            if (str == null) {
                alVar.j(Boolean.FALSE);
                return woiVar;
            }
            c46Var.e.getClass();
            ni4 ni4VarA0 = sy1.a0(d46.e(d46.a(str)));
            byte[] bArrC = ni4VarA0 != null ? d46.c(str, ni4VarA0.b()) : null;
            if (bArrC == null) {
                alVar.j(Boolean.FALSE);
                return woiVar;
            }
            OutputStream outputStreamOpenOutputStream = c46Var.b.getContentResolver().openOutputStream((Uri) this.A, "wt");
            if (outputStreamOpenOutputStream == null) {
                throw new IllegalStateException("Could not open output stream");
            }
            try {
                outputStreamOpenOutputStream.write(bArrC);
                outputStreamOpenOutputStream.close();
                c46.n.getClass();
                alVar.j(Boolean.TRUE);
                return woiVar;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(outputStreamOpenOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            leg.g0(c46.n.a, "Legacy backup export failed", e);
            alVar.j(Boolean.FALSE);
            return woiVar;
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                ((kd) v((ja3) obj2, (lw) obj)).x(woiVar);
                return jc3Var;
            case 2:
                ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 3:
                return ((kd) v((ja3) obj2, (usb) obj)).x(woiVar);
            case 4:
                return ((kd) v((ja3) obj2, (vsb) obj)).x(woiVar);
            case 5:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                ((kd) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 7:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((kd) v((ja3) obj2, (gt5) obj)).x(woiVar);
            case 16:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((kd) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 19:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((kd) v((ja3) obj2, (usb) obj)).x(woiVar);
            case 21:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 24:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((kd) v((ja3) obj2, (rm9) obj)).x(woiVar);
            default:
                return ((kd) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                kd kdVar = new kd(this.z, this.A, this.B, ja3Var, (byte) 1);
                kdVar.y = obj;
                return kdVar;
            case 2:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 2);
            case 3:
                kd kdVar2 = new kd((rc0) this.A, (Context) this.y, (e4a) this.B, ja3Var);
                kdVar2.z = obj;
                return kdVar2;
            case 4:
                kd kdVar3 = new kd((p4) this.B, (Context) this.y, (hc0) this.A, ja3Var);
                kdVar3.z = obj;
                return kdVar3;
            case 5:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 5);
            case 6:
                kd kdVar4 = new kd((String) this.z, (yc1) this.A, this.x, (String) this.B, ja3Var);
                kdVar4.y = obj;
                return kdVar4;
            case 7:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 7);
            case 8:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 8);
            case 9:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 9);
            case 10:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 10);
            case 11:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 11);
            case 12:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new kd((byte) 13, ja3Var, this.A, this.B);
            case 14:
                kd kdVar5 = new kd(this.z, this.A, this.B, ja3Var, (byte) 14);
                kdVar5.y = obj;
                return kdVar5;
            case 15:
                kd kdVar6 = new kd((byte) 15, ja3Var, this.A, this.B);
                kdVar6.z = obj;
                return kdVar6;
            case 16:
                return new kd((fx4) this.y, (hx4) this.A, (zwh) this.B, (String) this.z, ja3Var);
            case 17:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 17);
            case 18:
                kd kdVar7 = new kd((byte) 18, ja3Var, this.A, this.B);
                kdVar7.z = obj;
                return kdVar7;
            case 19:
                kd kdVar8 = new kd(this.z, this.A, this.B, ja3Var, (byte) 19);
                kdVar8.y = obj;
                return kdVar8;
            case 20:
                kd kdVar9 = new kd((String) this.z, (Context) this.y, ja3Var);
                kdVar9.B = obj;
                return kdVar9;
            case 21:
                kd kdVar10 = new kd(this.z, this.A, this.B, ja3Var, (byte) 21);
                kdVar10.y = obj;
                return kdVar10;
            case 22:
                kd kdVar11 = new kd((Context) this.y, (hr) this.A, (z7) this.B, ja3Var);
                kdVar11.z = obj;
                return kdVar11;
            case 23:
                return new kd((vu6) this.z, (et5) this.A, (Context) this.y, (Resources) this.B, ja3Var);
            case 24:
                return new kd(this.z, this.A, this.B, ja3Var, (byte) 24);
            case 25:
                return new kd(this.y, this.z, this.A, this.B, ja3Var, (byte) 25);
            case 26:
                return new kd((nu8) this.A, (String) this.z, (qz8) this.B, ja3Var);
            case 27:
                return new kd((byte) 27, ja3Var, this.y, this.A, this.B, (String) this.z);
            case 28:
                kd kdVar12 = new kd(this.z, this.A, this.B, ja3Var, (byte) 28);
                kdVar12.y = obj;
                return kdVar12;
            default:
                return new kd((byte) 29, ja3Var, this.y, this.A, this.B, (String) this.z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x032f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0553 A[Catch: Exception -> 0x0566, CancellationException -> 0x05fb, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x05fb, Exception -> 0x0566, blocks: (B:176:0x04a4, B:188:0x04d8, B:189:0x04db, B:190:0x04e4, B:192:0x0549, B:194:0x0553, B:180:0x04b4, B:182:0x04c0, B:185:0x04c7), top: B:396:0x04a0 }] */
    /* JADX WARN: Code duplicated, block: B:438:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x0357 -> B:128:0x0358). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x035b -> B:130:0x035d). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        usb usbVar;
        Object objC;
        d4a d4aVarC;
        long jG;
        Object objB;
        Object objB2;
        Object objA;
        Object value;
        x44 x44Var;
        tdb tdbVar;
        ecb ecbVar;
        Object objQ;
        ecb ecbVar2;
        Object value2;
        x44 x44Var2;
        tdb tdbVar2;
        o54 o54Var;
        Iterator it;
        Object acdVar;
        Object value3;
        x44 x44VarA;
        Object objQ2;
        Object obj2;
        o1d o1dVar;
        zf4 zf4Var;
        Object objT;
        int i;
        ly0 ly0Var;
        Object value4;
        Object objT2;
        Object value5;
        Object value6;
        kd kdVar = this;
        byte b = kdVar.w;
        byte b2 = 3;
        byte b3 = 2;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        byte b4 = 1;
        boolean z = false;
        boolean z2 = false;
        switch (b) {
            case 0:
                boolean z3 = kdVar.x;
                if (!z3) {
                    d26.N(obj);
                    Context context = (Context) kdVar.y;
                    String str = (String) kdVar.z;
                    hc0 hc0Var = (hc0) kdVar.A;
                    v2a v2aVar = (v2a) kdVar.B;
                    kdVar.x = true;
                    Class<?> cls = Class.forName(str);
                    if (jd.class.isAssignableFrom(cls)) {
                        Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                        objNewInstance.getClass();
                        Object objA2 = ((jd) objNewInstance).a(context, hc0Var, v2aVar, kdVar);
                        if (objA2 != jc3Var) {
                            objA2 = woiVar;
                        }
                        return objA2 == jc3Var ? jc3Var : woiVar;
                    }
                    ds.r("Provided class must implement ActionCallback.");
                } else {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 1:
                lw lwVar = (lw) kdVar.y;
                boolean z4 = kdVar.x;
                if (z4) {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                ha haVar = new ha(lwVar, (p9) kdVar.z, (mv) kdVar.A, (pp7) kdVar.B, null, (byte) 1);
                kdVar.y = null;
                kdVar.x = true;
                if (bv3.q(kdVar, haVar) == jc3Var) {
                    return jc3Var;
                }
                qp3.j();
                return null;
            case 2:
                boolean z5 = kdVar.x;
                if (z5) {
                    if (z5) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                egi egiVar = (egi) kdVar.y;
                ly lyVar = new ly((j27) kdVar.z, (j1d) kdVar.A, (m1d) kdVar.B);
                kdVar.x = true;
                egiVar.b(lyVar, kdVar);
                return jc3Var;
            case 3:
                Context context2 = (Context) kdVar.y;
                rc0 rc0Var = (rc0) kdVar.A;
                boolean z6 = kdVar.x;
                if (z6) {
                    if (z6) {
                        usbVar = (usb) kdVar.z;
                        d26.N(obj);
                        objC = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                usbVar = (usb) kdVar.z;
                if (rc0Var.h.getValue() == null) {
                    uj7 uj7Var = uj7.c;
                    cy5 cy5Var = cy5.a;
                    String str2 = rc0Var.a;
                    kdVar.z = usbVar;
                    kdVar.x = true;
                    objC = cy5Var.c(context2, uj7Var, str2, kdVar);
                    if (objC == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    objC = null;
                }
                e4a e4aVar = (e4a) kdVar.B;
                syf syfVarH = xyf.h();
                d4a d4aVar = syfVarH instanceof d4a ? (d4a) syfVarH : null;
                if (d4aVar == null || (d4aVarC = d4aVar.C(null, null)) == null) {
                    ds.r("Cannot create a mutable snapshot of a read-only snapshot");
                    return null;
                }
                try {
                    syf syfVarJ = d4aVarC.j();
                    try {
                        hc0 hc0Var2 = rc0Var.f;
                        f4b f4bVar = rc0Var.i;
                        if (!dbg.b0(hc0Var2)) {
                            Object systemService = context2.getSystemService("appwidget");
                            systemService.getClass();
                            AppWidgetManager appWidgetManager = (AppWidgetManager) systemService;
                            DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                            AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(hc0Var2.a);
                            if (appWidgetInfo == null) {
                                jG = 0;
                            } else {
                                int iMin = Math.min(appWidgetInfo.minWidth, (appWidgetInfo.resizeMode & 1) != 0 ? appWidgetInfo.minResizeWidth : Integer.MAX_VALUE);
                                int iMin2 = Math.min(appWidgetInfo.minHeight, (appWidgetInfo.resizeMode & 2) != 0 ? appWidgetInfo.minResizeHeight : Integer.MAX_VALUE);
                                float f = displayMetrics.density;
                                jG = ayc.g(iMin / f, iMin2 / f);
                            }
                            e4aVar.setValue(new ff4(jG));
                            if (((Bundle) f4bVar.getValue()) == null) {
                                f4bVar.setValue(appWidgetManager.getAppWidgetOptions(hc0Var2.a));
                            }
                        }
                        if (objC != null) {
                            rc0Var.h.setValue(objC);
                        }
                        usbVar.setValue(Boolean.TRUE);
                        syf.q(syfVarJ);
                        d4aVarC.w().x();
                        d4aVarC.c();
                        return woiVar;
                    } catch (Throwable th) {
                        syf.q(syfVarJ);
                        throw th;
                    }
                } catch (Throwable th2) {
                    d4aVarC.c();
                    throw th2;
                }
            case 4:
                boolean z7 = kdVar.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                tc0 tc0Var = new tc0(new AtomicReference(null), (vsb) kdVar.z);
                c0 c0Var = new c0(kdVar.B, kdVar.y, kdVar.A, (ja3) null, (byte) 6);
                kdVar.x = true;
                return i53.T(tc0Var, c0Var, kdVar) == jc3Var ? jc3Var : woiVar;
            case 5:
                Context context3 = (Context) kdVar.y;
                boolean z8 = kdVar.x;
                if (!z8) {
                    d26.N(obj);
                    bzc bzcVarA = nsf.a(context3);
                    hv6 hv6Var = new hv6(context3);
                    hv6Var.c = (Uri) kdVar.z;
                    hv6Var.c(s06.c(2048, 2048));
                    ov6.a(hv6Var);
                    kv6 kv6VarA = hv6Var.a();
                    kdVar.x = true;
                    objB = bzcVarA.b(kv6VarA, kdVar);
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB = obj;
                }
                qt6 qt6VarA = ((pv6) objB).a();
                Bitmap bitmapN0 = qt6VarA != null ? qgl.n0(qt6VarA) : null;
                if (bitmapN0 == null) {
                    ((et5) kdVar.A).b();
                    return woiVar;
                }
                ((e4a) kdVar.B).setValue(bitmapN0);
                return woiVar;
            case 6:
                String str3 = (String) kdVar.B;
                yc1 yc1Var = (yc1) kdVar.A;
                qpb qpbVar = yc1Var.h;
                t3a t3aVar = (t3a) kdVar.y;
                d26.N(obj);
                String str4 = (String) kdVar.z;
                if (str4 != null && !xcg.X0(str4)) {
                    t3aVar.e(yc1Var.g, str4);
                }
                if (kdVar.x) {
                    if (str3 == null || xcg.X0(str3)) {
                        t3aVar.d(qpbVar);
                    } else {
                        t3aVar.e(qpbVar, str3);
                    }
                }
                return woiVar;
            case 7:
                boolean z9 = kdVar.x;
                if (!z9) {
                    d26.N(obj);
                    cyf cyfVar = (cyf) kdVar.y;
                    String str5 = (String) kdVar.z;
                    String str6 = (String) kdVar.A;
                    kdVar.x = true;
                    objB2 = cyf.b(cyfVar, str5, str6, xxf.q, kdVar, 4);
                    if (objB2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB2 = obj;
                }
                ((gt5) kdVar.B).j(((hyf) objB2) == hyf.t ? ft2.a : is2.a);
                return woiVar;
            case 8:
                boolean z10 = kdVar.x;
                if (!z10) {
                    d26.N(obj);
                    Long l = (Long) kdVar.y;
                    if (l == null) {
                        return woiVar;
                    }
                    ListIterator listIterator = ((v2) kdVar.z).listIterator(0);
                    int i2 = 0;
                    while (true) {
                        if (!listIterator.hasNext()) {
                            i2 = -1;
                        } else if (((yth) listIterator.next()).a != l.longValue()) {
                            i2++;
                        }
                    }
                    if (i2 >= 0) {
                        do7 do7Var = (do7) kdVar.A;
                        kdVar.x = true;
                        pq6 pq6Var = do7.w;
                        if (do7Var.f(i2, 0, kdVar) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((et5) kdVar.B).b();
                return woiVar;
            case 9:
                boolean z11 = kdVar.x;
                if (!z11) {
                    d26.N(obj);
                    na6 na6Var = (na6) kdVar.y;
                    bdk bdkVar = (bdk) kdVar.z;
                    kdVar.x = true;
                    objA = d63.a(na6Var, bdkVar, kdVar);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objA = obj;
                }
                ((AtomicInteger) kdVar.A).set(((Number) objA).intValue());
                ((h78) kdVar.B).cancel(true);
                return woiVar;
            case 10:
                boolean z12 = kdVar.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) kdVar.y;
                o78 o78Var = (o78) kdVar.z;
                na6 na6Var2 = (na6) kdVar.A;
                bdk bdkVar2 = (bdk) kdVar.B;
                kdVar.x = true;
                Object objG = constraintTrackingWorker.g(o78Var, na6Var2, bdkVar2, kdVar);
                return objG == jc3Var ? jc3Var : objG;
            case 11:
                boolean z13 = kdVar.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                do7 do7Var2 = (do7) kdVar.y;
                gt5 gt5Var = (gt5) kdVar.z;
                vv1 vv1Var = (vv1) kdVar.A;
                u47 u47Var = (u47) kdVar.B;
                kdVar.x = true;
                s1b s1bVar = us3.a;
                Object objA3 = e77.W(new i52(do7Var2, b3)).a(new y32(do7Var2, gt5Var, vv1Var, u47Var, (byte) 3), kdVar);
                if (objA3 != jc3Var) {
                    objA3 = woiVar;
                }
                return objA3 == jc3Var ? jc3Var : woiVar;
            case 12:
                zbb zbbVar = (zbb) kdVar.z;
                z9h z9hVar = (z9h) kdVar.A;
                o54 o54Var2 = (o54) kdVar.y;
                vmb vmbVar = o54Var2.u;
                n5g n5gVar = o54Var2.o;
                boolean z14 = kdVar.x;
                try {
                    if (!z14) {
                        d26.N(obj);
                        LinkedHashMap linkedHashMap = (LinkedHashMap) vmbVar.t;
                        ecbVar = (ecb) linkedHashMap.remove(zbbVar);
                        if (ecbVar != null) {
                            linkedHashMap.put(zbbVar, ecbVar);
                        } else {
                            ecbVar = null;
                        }
                        if (ecbVar == null) {
                            kdVar.x = true;
                            objQ = bv3.q(kdVar, new i54(zbbVar, o54Var2, null));
                            if (objQ == jc3Var) {
                                return jc3Var;
                            }
                        }
                        ecbVar2 = ecbVar;
                        o54Var2.v.put(z9hVar, zbbVar);
                        vmbVar.q(zbbVar, ecbVar2);
                        do {
                            value2 = n5gVar.getValue();
                            x44Var2 = (x44) value2;
                            x44Var2.getClass();
                            z9hVar.getClass();
                            tdbVar2 = x44Var2.d;
                        } while (!n5gVar.i(value2, x44.a(x44Var2, false, null, null, tdbVar2.i(z9hVar, ccb.a((ccb) jk8.R(z9hVar, tdbVar2), null, ecbVar2, false, null, 1)), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855)));
                        if (((x44) n5gVar.getValue()).c == z9hVar) {
                            return woiVar;
                        }
                        i53.A(e9e.r(o54Var2), o54Var2.m, null, new lg0(b2, (ja3) (z ? 1 : 0), (Object) o54Var2, (Object) z9hVar), 2);
                        o54Var2.f();
                        return woiVar;
                    }
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objQ = obj;
                    ecbVar = (ecb) objQ;
                    ecbVar2 = ecbVar;
                    o54Var2.v.put(z9hVar, zbbVar);
                    vmbVar.q(zbbVar, ecbVar2);
                    do {
                        value2 = n5gVar.getValue();
                        x44Var2 = (x44) value2;
                        x44Var2.getClass();
                        z9hVar.getClass();
                        tdbVar2 = x44Var2.d;
                    } while (!n5gVar.i(value2, x44.a(x44Var2, false, null, null, tdbVar2.i(z9hVar, ccb.a((ccb) jk8.R(z9hVar, tdbVar2), null, ecbVar2, false, null, 1)), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855)));
                    if (((x44) n5gVar.getValue()).c == z9hVar) {
                        return woiVar;
                    }
                    i53.A(e9e.r(o54Var2), o54Var2.m, null, new lg0(b2, (ja3) (z ? 1 : 0), (Object) o54Var2, (Object) z9hVar), 2);
                    o54Var2.f();
                    return woiVar;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0(o54Var2.q.a, "Loading " + z9hVar + " stats failed for " + ((y9h) kdVar.B), e2);
                    if (((x44) n5gVar.getValue()).c != z9hVar) {
                        return woiVar;
                    }
                    do {
                        value = n5gVar.getValue();
                        x44Var = (x44) value;
                        x44Var.getClass();
                        z9hVar.getClass();
                        tdbVar = x44Var.d;
                    } while (!n5gVar.i(value, x44.a(x44Var, false, null, null, tdbVar.i(z9hVar, ccb.a((ccb) jk8.R(z9hVar, tdbVar), null, null, false, gk7.L(e2), 3)), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855)));
                    return woiVar;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                z9h z9hVar2 = (z9h) kdVar.A;
                boolean z15 = kdVar.x;
                if (!z15) {
                    d26.N(obj);
                    ws4 ws4Var = z9h.w;
                    ArrayList arrayListU = tb2.u(ws4Var);
                    g2 g2Var = new g2(ws4Var);
                    while (g2Var.hasNext()) {
                        Object next = g2Var.next();
                        if (((z9h) next) != z9hVar2) {
                            arrayListU.add(next);
                        }
                    }
                    List listN1 = ql2.n1(arrayListU, new s7(z9hVar2, (byte) 6));
                    o54Var = (o54) kdVar.B;
                    it = listN1.iterator();
                } else {
                    if (!z15) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = (Iterator) kdVar.z;
                    o54Var = (o54) kdVar.y;
                    d26.N(obj);
                }
                while (it.hasNext()) {
                    u97 u97VarE = o54Var.e((z9h) it.next(), false);
                    kdVar.y = o54Var;
                    kdVar.z = it;
                    kdVar.x = true;
                    if (((da7) u97VarE).v(kdVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 14:
                y9h y9hVar = (y9h) kdVar.B;
                o54 o54Var3 = (o54) kdVar.z;
                boolean z16 = kdVar.x;
                try {
                    if (!z16) {
                        d26.N(obj);
                        n54 n54Var = new n54((zd9) kdVar.A, (o54) kdVar.z, y9hVar, ((Boolean) o54Var3.g.c.q.getValue()).booleanValue() ? 1 : 0, (ja3) null);
                        kdVar.y = null;
                        kdVar.x = true;
                        objQ2 = bv3.q(kdVar, n54Var);
                        if (objQ2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z16) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objQ2 = obj;
                    }
                    acdVar = (v2) objQ2;
                    break;
                } catch (Throwable th3) {
                    acdVar = new acd(th3);
                }
                if (acdVar instanceof acd) {
                    return woiVar;
                }
                v2 v2Var = (v2) acdVar;
                n5g n5gVar2 = o54Var3.o;
                do {
                    value3 = n5gVar2.getValue();
                    x44VarA = (x44) value3;
                    if (x44VarA.b().a.equals(y9hVar)) {
                        x44VarA = x44.a(x44VarA, false, null, null, null, null, null, null, null, v2Var, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108607);
                    }
                } while (!n5gVar2.i(value3, x44VarA));
                return woiVar;
            case 15:
                o1d o1dVar2 = (o1d) kdVar.A;
                gt5 gt5Var2 = (gt5) kdVar.z;
                boolean z17 = kdVar.x;
                if (!z17) {
                    d26.N(obj);
                    obj2 = o1dVar2.q;
                    if (!(obj2 instanceof yf4) || (obj2 instanceof vf4)) {
                        return woiVar;
                    }
                    wf4 wf4Var = obj2 instanceof wf4 ? (wf4) obj2 : null;
                    if (wf4Var != null) {
                        gt5Var2.j(wf4Var);
                    }
                    rp1 rp1Var = ((qg4) kdVar.B).M;
                    if (rp1Var != null) {
                        kdVar.z = gt5Var2;
                        kdVar.y = o1dVar2;
                        kdVar.x = true;
                        objT = rp1Var.t(kdVar);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                        o1dVar = o1dVar2;
                    } else {
                        o1dVar = o1dVar2;
                        zf4Var = null;
                    }
                    o1dVar.q = zf4Var;
                    obj2 = o1dVar2.q;
                    if (obj2 instanceof yf4) {
                        return woiVar;
                    }
                    return woiVar;
                }
                if (!z17) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o1d o1dVar3 = (o1d) kdVar.y;
                d26.N(obj);
                o1dVar = o1dVar3;
                objT = obj;
                zf4Var = (zf4) objT;
                o1dVar.q = zf4Var;
                obj2 = o1dVar2.q;
                if (obj2 instanceof yf4) {
                    return woiVar;
                }
                return woiVar;
            case 16:
                fx4 fx4Var = (fx4) kdVar.y;
                zwh zwhVar = (zwh) kdVar.B;
                yyh yyhVar = zwhVar.f;
                int i3 = zwhVar.b;
                hx4 hx4Var = (hx4) kdVar.A;
                boolean z18 = kdVar.x;
                if (!z18) {
                    d26.N(obj);
                    fx4Var.h.b(new uo(hx4Var.a));
                    w6j w6jVar = fx4Var.c;
                    String str7 = hx4Var.a;
                    int i4 = hx4Var.c;
                    int i5 = zwhVar.b;
                    String str8 = (String) kdVar.z;
                    String strValueOf = String.valueOf(yyhVar.a);
                    Integer num = yyhVar.d;
                    String str9 = yyhVar.c;
                    String str10 = zwhVar.l;
                    String str11 = zwhVar.d;
                    String str12 = hx4Var.b;
                    kdVar.x = true;
                    i = i3;
                    kdVar = this;
                    if (w6j.a(w6jVar, str7, i4, i5, str8, strValueOf, num, str9, str10, str11, str12, null, null, null, null, null, null, null, null, this, 2096128) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    i = i3;
                }
                fpc fpcVar = fx4Var.i;
                wh9 wh9Var = wh9.w;
                String str13 = hx4Var.b;
                int i6 = hx4Var.c;
                int i7 = i;
                String strM = cg5.m(str13, " ", lt4.x(i6, i7));
                String str14 = hx4Var.a;
                fpcVar.a(new gpc(wh9Var, strM, str14, hx4Var.f, str14, new Integer(i6), new Integer(i7), null, hx4Var.m, null, null, 1664));
                fx4Var.n(i6, i7, hx4Var.a, (String) kdVar.z);
                return woiVar;
            case 17:
                t95 t95Var = (t95) kdVar.y;
                boolean z19 = kdVar.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((f4b) t95Var.a.b).setValue(n95.q);
                if (((y95) kdVar.z) == null) {
                    return woiVar;
                }
                ss7 ss7Var = (ss7) kdVar.A;
                lb1 lb1Var = new lb1(b4, (ja3) (z2 ? 1 : 0), kdVar.B, (Object) t95Var);
                kdVar.x = true;
                return rn3.N(ss7Var, ds7.v, lb1Var, kdVar) == jc3Var ? jc3Var : woiVar;
            case 18:
                sg5 sg5Var = (sg5) kdVar.z;
                boolean z20 = kdVar.x;
                if (!z20) {
                    d26.N(obj);
                    zp2 zp2Var = (zp2) kdVar.A;
                    ly0 ly0Var2 = new ly0((Serializable) kdVar.B, sg5Var, (byte) 9);
                    try {
                        kdVar.z = null;
                        kdVar.y = ly0Var2;
                        kdVar.x = true;
                        return zp2Var.a(ly0Var2, kdVar) == jc3Var ? jc3Var : woiVar;
                    } catch (k e3) {
                        e = e3;
                        ly0Var = ly0Var2;
                    }
                } else {
                    if (!z20) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ly0Var = (ly0) kdVar.y;
                    try {
                        d26.N(obj);
                        return woiVar;
                    } catch (k e4) {
                        e = e4;
                    }
                }
                if (e.q != ly0Var) {
                    throw e;
                }
                yb3 yb3Var = kdVar.t;
                yb3Var.getClass();
                ick.O(yb3Var);
                return woiVar;
            case 19:
                return z(obj);
            case 20:
                return A(obj);
            case 21:
                hc3 hc3Var = (hc3) kdVar.y;
                boolean z21 = kdVar.x;
                if (z21) {
                    if (z21) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((e4a) kdVar.z).setValue(Boolean.FALSE);
                i53.A(hc3Var, null, null, new qj6((yj2) kdVar.B, null), 3);
                ml7 ml7Var = (ml7) kdVar.A;
                kdVar.y = null;
                kdVar.x = true;
                return ml7.f(ml7Var, kdVar) == jc3Var ? jc3Var : woiVar;
            case 22:
                return B(obj);
            case 23:
                boolean z22 = kdVar.x;
                if (z22) {
                    if (!z22) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                myc mycVar = ((vu6) kdVar.z).q;
                xh xhVar = new xh((et5) kdVar.A, (Context) kdVar.y, (Resources) kdVar.B, (ja3) null);
                mycVar.getClass();
                kdVar.x = true;
                if (ual.u(mycVar, xhVar, kdVar) == jc3Var) {
                    return jc3Var;
                }
                ds.r("SharedFlow never completes, this call should never return.");
                return null;
            case 24:
                return C(obj);
            case 25:
                return E(obj);
            case 26:
                return F(obj);
            case 27:
                return G(obj);
            case 28:
                return H(obj);
            default:
                f5a f5aVar = (f5a) kdVar.y;
                boolean z23 = kdVar.x;
                if (z23) {
                    if (z23) {
                        d26.N(obj);
                        objT2 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                n5g n5gVar3 = f5aVar.e;
                do {
                    value4 = n5gVar3.getValue();
                } while (!n5gVar3.i(value4, c5a.a((c5a) value4, null, null, null, null, false, null, null, null, false, null, false, true, null, false, null, 61439)));
                w1 w1VarB = f5aVar.c.b();
                yth ythVarK = sqh.K((qti) kdVar.A);
                String str15 = (String) kdVar.z;
                boolean z24 = ((c5a) f5aVar.e.getValue()).j;
                euh euhVar = (euh) kdVar.B;
                kdVar.x = true;
                objT2 = ((xq2) w1VarB.t).T(ythVarK, str15, z24, euhVar, kdVar);
                if (objT2 == jc3Var) {
                    return jc3Var;
                }
                oq2 oq2Var = (oq2) objT2;
                if (oq2Var instanceof nq2) {
                    n5g n5gVar4 = f5aVar.e;
                    do {
                        value6 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value6, c5a.a((c5a) value6, null, null, null, null, false, null, null, "", false, null, false, false, null, false, null, 59519)));
                    return woiVar;
                }
                if (!(oq2Var instanceof mq2)) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar5 = f5aVar.e;
                do {
                    value5 = n5gVar5.getValue();
                } while (!n5gVar5.i(value5, c5a.a((c5a) value5, null, null, null, null, false, null, null, null, false, null, false, false, null, false, ((mq2) oq2Var).a, 28671)));
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(byte b, ja3 ja3Var, Object obj, Object obj2, Object obj3, String str) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.A = obj2;
        this.z = str;
        this.B = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(p4 p4Var, Context context, hc0 hc0Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.B = p4Var;
        this.y = context;
        this.A = hc0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(rc0 rc0Var, Context context, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.A = rc0Var;
        this.y = context;
        this.B = e4aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(vu6 vu6Var, et5 et5Var, Context context, Resources resources, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 23;
        this.z = vu6Var;
        this.A = et5Var;
        this.y = context;
        this.B = resources;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(nu8 nu8Var, String str, qz8 qz8Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 26;
        this.A = nu8Var;
        this.z = str;
        this.B = qz8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(Context context, hr hrVar, z7 z7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 22;
        this.y = context;
        this.A = hrVar;
        this.B = z7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(String str, yc1 yc1Var, boolean z, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 6;
        this.z = str;
        this.A = yc1Var;
        this.x = z;
        this.B = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(String str, Context context, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 20;
        this.z = str;
        this.y = context;
    }
}
