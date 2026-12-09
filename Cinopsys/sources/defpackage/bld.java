package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bld implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ jld t;

    public /* synthetic */ bld(jld jldVar, byte b) {
        this.q = b;
        this.t = jldVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        Object value3;
        byte b = this.q;
        woi woiVar = woi.a;
        jld jldVar = this.t;
        switch (b) {
            case 0:
                yld yldVar = (yld) obj;
                n5g n5gVar = jldVar.f;
                yld yldVar2 = jldVar.h;
                if (yldVar != null) {
                    String str = yldVar.h;
                    String str2 = yldVar.f;
                    String str3 = yldVar.g;
                    jldVar.h = yldVar;
                    while (true) {
                        Object value4 = n5gVar.getValue();
                        ald aldVar = (ald) value4;
                        String str4 = yldVar.e;
                        mx6 mx6VarH0 = ayc.h0(fcb.y(str2, str3, str));
                        boolean z = true;
                        if (gmd.h(str2, str3, "") == null) {
                            z = false;
                        }
                        yld yldVar3 = yldVar;
                        if (!n5gVar.i(value4, ald.a(aldVar, null, str4, null, mx6VarH0, z, null, false, false, false, false, 0, false, false, false, null, 32741))) {
                            yldVar = yldVar3;
                        } else if (yldVar2 != null && (!e77.i(yldVar2.g, str3) || !e77.i(yldVar2.h, str))) {
                            jldVar.i = 1;
                            do {
                                value = n5gVar.getValue();
                            } while (!n5gVar.i(value, ald.a((ald) value, null, null, null, null, false, dvf.t, false, false, false, true, 0, false, false, false, null, 31199)));
                            jldVar.e(false);
                        }
                    }
                } else if (yldVar2 != null) {
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, ald.a((ald) value2, null, null, null, null, false, null, false, false, false, false, 0, false, false, true, null, 24575)));
                }
                break;
            default:
                swf swfVar = (swf) obj;
                n5g n5gVar2 = jldVar.f;
                do {
                    value3 = n5gVar2.getValue();
                } while (!n5gVar2.i(value3, ald.a((ald) value3, null, null, null, null, false, null, false, false, false, false, 0, false, false, false, q6e.U(swfVar), 16383)));
                break;
        }
        return woiVar;
    }
}
