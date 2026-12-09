package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zu2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ cv2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zu2(cv2 cv2Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cv2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((zu2) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            default:
                ((zu2) v((ja3) obj2, (String) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        cv2 cv2Var = this.y;
        switch (b) {
            case 0:
                zu2 zu2Var = new zu2(cv2Var, ja3Var, (byte) 0);
                zu2Var.x = obj;
                return zu2Var;
            default:
                zu2 zu2Var2 = new zu2(cv2Var, ja3Var, (byte) 1);
                zu2Var2.x = obj;
                return zu2Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        byte b = this.w;
        woi woiVar = woi.a;
        cv2 cv2Var = this.y;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                Map map = (Map) obj2;
                d26.N(obj);
                n5g n5gVar = cv2Var.n;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, nu2.a((nu2) value, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, ayc.l0(map), null, null, null, null, null, null, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -131073, 2047)));
                break;
            default:
                String str = (String) obj2;
                d26.N(obj);
                n5g n5gVar2 = cv2Var.n;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, nu2.a((nu2) value2, null, false, false, false, null, null, false, false, null, null, null, null, false, 0, false, null, false, null, null, null, null, null, null, str, null, null, false, null, null, false, false, false, null, null, false, false, null, null, false, false, false, null, 0, -8388609, 2047)));
                break;
        }
        return woiVar;
    }
}
