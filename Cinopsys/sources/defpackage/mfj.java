package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mfj extends ojg implements gt5 {
    public final /* synthetic */ wh9 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public wgj x;
    public boolean y;
    public final /* synthetic */ wgj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mfj(wgj wgjVar, wh9 wh9Var, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.z = wgjVar;
        this.A = wh9Var;
        this.B = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((mfj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new mfj(this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new mfj(this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Long lJ0;
        Object objE;
        ce9 ce9Var;
        String strConcat;
        Long lJ1;
        Object objE2;
        byte b = this.w;
        String str = this.B;
        wh9 wh9Var = this.A;
        jc3 jc3Var = jc3.q;
        wgj wgjVar = this.z;
        mp4 mp4Var = mp4.q;
        switch (b) {
            case 0:
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    String strW = wgj.W(wh9Var);
                    if (strW == null || (lJ0 = edg.J0(str)) == null) {
                        return mp4Var;
                    }
                    long jLongValue = lJ0.longValue();
                    rcj rcjVar = wgjVar.b;
                    this.x = wgjVar;
                    this.y = true;
                    bm2 bm2Var = rcjVar.a;
                    objE = bm2Var.e(qo6.b, strW + "/" + jLongValue + "/lists", new ryi((byte) 9), new xdi(bm2Var, (byte) 25), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wgjVar = this.x;
                    d26.N(obj);
                    objE = obj;
                }
                wgjVar.getClass();
                Iterable<kmj> iterable = (Iterable) wgj.Y((pbd) objE, "lists");
                ArrayList arrayList = new ArrayList();
                for (kmj kmjVar : iterable) {
                    kmjVar.getClass();
                    Long l = kmjVar.a;
                    if (l != null) {
                        String strValueOf = String.valueOf(l.longValue());
                        String str2 = kmjVar.b;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        String str4 = kmjVar.c;
                        String str5 = (str4 == null || xcg.X0(str4)) ? null : str4;
                        Integer num = kmjVar.i;
                        int iIntValue = (num == null && (num = kmjVar.h) == null) ? 0 : num.intValue();
                        String str6 = kmjVar.d;
                        boolean z2 = (str6 == null || str6.equals("public")) ? false : true;
                        List<wmj> list = kmjVar.j;
                        if (list == null) {
                            list = mp4Var;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (wmj wmjVar : list) {
                            String str7 = wmjVar.i;
                            if (str7 == null) {
                                str7 = wmjVar.j;
                            }
                            if (str7 == null) {
                                strConcat = null;
                            } else {
                                if (xcg.X0(str7)) {
                                    str7 = null;
                                }
                                if (str7 != null) {
                                    strConcat = "https://image.tmdb.org/t/p/w500".concat(str7);
                                } else {
                                    strConcat = null;
                                }
                            }
                            if (strConcat != null) {
                                arrayList2.add(strConcat);
                            }
                        }
                        ce9Var = new ce9(strValueOf, str3, str5, null, iIntValue, false, z2, ayc.k0(arrayList2));
                    } else {
                        ce9Var = null;
                    }
                    if (ce9Var != null) {
                        arrayList.add(ce9Var);
                    }
                }
                return arrayList;
            default:
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    String strW2 = wgj.W(wh9Var);
                    if (strW2 == null || (lJ1 = edg.J0(str)) == null) {
                        return mp4Var;
                    }
                    long jLongValue2 = lJ1.longValue();
                    rcj rcjVar2 = wgjVar.b;
                    this.x = wgjVar;
                    this.y = true;
                    bm2 bm2Var2 = rcjVar2.a;
                    objE2 = bm2Var2.e(qo6.b, strW2 + "/" + jLongValue2 + "/similar", new ryi((byte) 10), new qcj(bm2Var2, (byte) 3), this);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wgjVar = this.x;
                    d26.N(obj);
                    objE2 = obj;
                }
                wgjVar.getClass();
                Iterable iterable2 = (Iterable) wgj.Y((pbd) objE2, "similar");
                ArrayList arrayList3 = new ArrayList();
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    qh9 qh9VarU = bgd.U((r2k) it.next(), "US");
                    if (qh9VarU != null) {
                        arrayList3.add(qh9VarU);
                    }
                }
                return arrayList3;
        }
    }
}
