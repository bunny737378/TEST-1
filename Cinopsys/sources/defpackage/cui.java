package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cui implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fui t;

    public /* synthetic */ cui(fui fuiVar, byte b) {
        this.q = b;
        this.t = fuiVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        byte b = this.q;
        woi woiVar = woi.a;
        fui fuiVar = this.t;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar = fuiVar.i;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, aui.a((aui) value, null, false, false, false, null, null, null, null, zBooleanValue, false, false, 3583)));
                break;
            default:
                Map map = (Map) obj;
                n5g n5gVar2 = fuiVar.i;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, aui.a((aui) value2, null, false, false, false, null, null, null, ayc.l0(map), false, false, false, 3839)));
                break;
        }
        return woiVar;
    }
}
