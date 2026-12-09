package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class om4 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ om4(String str, byte b) {
        this.q = b;
        this.t = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    @Override // defpackage.et5
    public final Object b() {
        vtc vtcVar;
        rxc rxcVar;
        byte b = this.q;
        Object obj = null;
        String str = this.t;
        switch (b) {
            case 0:
                return tl8.B(str);
            case 1:
                return tl8.B(str);
            case 2:
                return tl8.B(str);
            case 3:
                for (Object obj2 : vtc.w) {
                    if (e77.i(((vtc) obj2).name(), str)) {
                        obj = obj2;
                        vtcVar = (vtc) obj;
                        if (vtcVar == null) {
                            vtcVar = vtc.q;
                        }
                        return tl8.B(vtcVar);
                    }
                }
                vtcVar = (vtc) obj;
                if (vtcVar == null) {
                    vtcVar = vtc.q;
                }
                return tl8.B(vtcVar);
            default:
                for (Object obj3 : rxc.w) {
                    if (e77.i(((rxc) obj3).name(), str)) {
                        obj = obj3;
                        rxcVar = (rxc) obj;
                        if (rxcVar == null) {
                            rxcVar = rxc.q;
                        }
                        return tl8.B(rxcVar);
                    }
                }
                rxcVar = (rxc) obj;
                if (rxcVar == null) {
                    rxcVar = rxc.q;
                }
                return tl8.B(rxcVar);
        }
    }
}
