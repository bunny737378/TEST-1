package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cwf implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hwf t;

    public /* synthetic */ cwf(hwf hwfVar, byte b) {
        this.q = b;
        this.t = hwfVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        Object value3;
        byte b = this.q;
        woi woiVar = woi.a;
        hwf hwfVar = this.t;
        switch (b) {
            case 0:
                jwf jwfVar = (jwf) obj;
                n5g n5gVar = hwfVar.f;
                jwf jwfVar2 = hwfVar.h;
                if (jwfVar == null) {
                    if (jwfVar2 != null) {
                        do {
                            value2 = n5gVar.getValue();
                        } while (!n5gVar.i(value2, bwf.a((bwf) value2, null, null, false, null, null, 0, null, null, false, false, false, false, 0, false, false, true, null, 98303)));
                    }
                    return woiVar;
                }
                String str = jwfVar.c;
                hwfVar.h = jwfVar;
                while (true) {
                    Object value4 = n5gVar.getValue();
                    bwf bwfVar = (bwf) value4;
                    String str2 = jwfVar.e;
                    boolean z = str == null;
                    String str3 = jwfVar.i;
                    ywf.t.getClass();
                    woi woiVar2 = woiVar;
                    if (n5gVar.i(value4, hwf.f(bwf.a(bwfVar, null, str2, z, okb.m(str3), null, 0, null, null, false, false, false, false, 0, false, false, false, null, 131057), jwfVar))) {
                        if (jwfVar2 == null) {
                            return woiVar2;
                        }
                        if (e77.i(jwfVar2.c, str) && e77.i(jwfVar2.f, jwfVar.f) && e77.i(jwfVar2.g, jwfVar.g) && e77.i(jwfVar2.h, jwfVar.h)) {
                            return woiVar2;
                        }
                        hwfVar.i = 1;
                        do {
                            value = n5gVar.getValue();
                        } while (!n5gVar.i(value, bwf.a((bwf) value, null, null, false, null, null, 0, null, dvf.t, false, false, false, true, 0, false, false, false, null, 124799)));
                        hwfVar.e(false);
                        return woiVar2;
                    }
                    woiVar = woiVar2;
                }
                break;
            default:
                swf swfVar = (swf) obj;
                n5g n5gVar2 = hwfVar.f;
                do {
                    value3 = n5gVar2.getValue();
                } while (!n5gVar2.i(value3, bwf.a((bwf) value3, null, null, false, null, null, 0, null, null, false, false, false, false, 0, false, false, false, q6e.U(swfVar), 65535)));
                return woiVar;
        }
    }
}
