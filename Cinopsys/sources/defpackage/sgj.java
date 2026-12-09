package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sgj extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w = 1;
    public byte x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sgj(wh9 wh9Var, wgj wgjVar, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = wh9Var;
        this.y = wgjVar;
        this.A = str;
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
        return ((sgj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        String str = this.A;
        wh9 wh9Var = this.z;
        wgj wgjVar = this.y;
        switch (b) {
            case 0:
                return new sgj(wh9Var, wgjVar, str, ja3Var);
            default:
                return new sgj(wgjVar, wh9Var, str, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Integer num;
        pbd pbdVar;
        List list;
        byte b = this.w;
        String str = this.A;
        jc3 jc3Var = jc3.q;
        wgj wgjVar = this.y;
        wh9 wh9Var = this.z;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    if (wh9Var == wh9.t) {
                        mv9 mv9Var = wgjVar.h;
                        this.x = (byte) 1;
                        if (mv9Var.F(str, 0L, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        ate ateVar = wgjVar.g;
                        this.x = (byte) 2;
                        if (ateVar.Q(0L, this, str) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (b2 != 1 && b2 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            default:
                zmh zmhVar = wgjVar.c;
                hhi hhiVar = wgjVar.d;
                byte b3 = this.x;
                List list2 = mp4.q;
                if (b3 == 0) {
                    d26.N(obj);
                    this.x = (byte) 1;
                    obj = wgjVar.c0(this, wh9Var, str);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            d26.N(obj);
                            pbdVar = (pbd) obj;
                            if (pbdVar.a()) {
                                vnh vnhVar = (vnh) pbdVar.d;
                                if (vnhVar != null) {
                                }
                                if (list != null) {
                                    list2 = list;
                                }
                                return uh7.Y(hhiVar.k(), g.B(list2));
                            }
                            return list2;
                        }
                        if (b3 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        pbdVar = (pbd) obj;
                        if (pbdVar.a()) {
                            vnh vnhVar2 = (vnh) pbdVar.d;
                            list = vnhVar2 != null ? vnhVar2.b : null;
                            if (list != null) {
                                list2 = list;
                            }
                            return uh7.Y(hhiVar.k(), g.B(list2));
                        }
                        return list2;
                    }
                    d26.N(obj);
                }
                vkj vkjVar = ((r2k) obj).c;
                if (vkjVar != null && (num = vkjVar.a) != null) {
                    int iIntValue = num.intValue();
                    String strL = hhiVar.l();
                    int iOrdinal = wh9Var.ordinal();
                    if (iOrdinal == 0) {
                        this.x = (byte) 2;
                        obj = zmhVar.g(iIntValue, this, strL);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar = (pbd) obj;
                        if (pbdVar.a()) {
                            vnh vnhVar3 = (vnh) pbdVar.d;
                            if (vnhVar3 != null) {
                            }
                            if (list != null) {
                                list2 = list;
                            }
                            return uh7.Y(hhiVar.k(), g.B(list2));
                        }
                    } else if (iOrdinal == 1) {
                        this.x = (byte) 3;
                        obj = zmhVar.l(iIntValue, this, strL);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                        pbdVar = (pbd) obj;
                        if (pbdVar.a()) {
                            vnh vnhVar4 = (vnh) pbdVar.d;
                            if (vnhVar4 != null) {
                            }
                            if (list != null) {
                                list2 = list;
                            }
                            return uh7.Y(hhiVar.k(), g.B(list2));
                        }
                    }
                }
                return list2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sgj(wgj wgjVar, wh9 wh9Var, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = wgjVar;
        this.z = wh9Var;
        this.A = str;
    }
}
