package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class aa implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ aa(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        byte b2 = 0;
        byte b3 = 1;
        byte b4 = 2;
        ja3 ja3Var2 = null;
        jc3 jc3Var = jc3.q;
        Object obj = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                Object objD = ayg.d(ombVar, null, null, new z(ombVar, (kb9) obj, (byte) 3), ja3Var, 7);
                return objD == jc3Var ? objD : woiVar;
            case 1:
                Object objV = zr4.v(ombVar, new ba((boolean[]) obj, ja3Var2, b2), ja3Var);
                return objV == jc3Var ? objV : woiVar;
            case 2:
                Object objV2 = zr4.v(ombVar, new ri9(b2, ja3Var2, (gt5) obj), ja3Var);
                return objV2 == jc3Var ? objV2 : woiVar;
            case 3:
                Object objV3 = zr4.v(ombVar, new tu((e4a) obj, ja3Var2, b4), ja3Var);
                return objV3 == jc3Var ? objV3 : woiVar;
            case 4:
                Object objD2 = ayg.d(ombVar, null, null, new i4c((et5) obj, b4), ja3Var, 7);
                return objD2 == jc3Var ? objD2 : woiVar;
            case 5:
                Object objT1 = ((vjg) ombVar).t1(ja3Var, new ba((ya3) obj, ja3Var2, b4));
                return objT1 == jc3Var ? objT1 : woiVar;
            case 6:
                Object objV4 = zr4.v(ombVar, new kdg((ldg) obj, null), ja3Var);
                return objV4 == jc3Var ? objV4 : woiVar;
            case 7:
                Object objV5 = zr4.v(ombVar, new ri9(b3, ja3Var2, new kne(1, (uzg) obj, uzg.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, (byte) 16)), ja3Var);
                if (objV5 != jc3Var) {
                    objV5 = woiVar;
                }
                return objV5 == jc3Var ? objV5 : woiVar;
            case 8:
                Object objQ = bv3.q(ja3Var, new ryd((byte) 11, ja3Var2, (h1h) obj, ombVar));
                return objQ == jc3Var ? objQ : woiVar;
            case 9:
                z2h z2hVar = (z2h) obj;
                Object objJ = h7e.J(ombVar, z2hVar.z, z2hVar.y, ja3Var);
                return objJ == jc3Var ? objJ : woiVar;
            case 10:
                Object objP = gk7.p(ombVar, (o0h) obj, ja3Var);
                return objP == jc3Var ? objP : woiVar;
            default:
                o7h o7hVar = (o7h) obj;
                if (((j56) o7hVar.b.getValue()) == null && ((rt6) o7hVar.c.getValue()) == null) {
                    return woiVar;
                }
                Object objT2 = ((vjg) ombVar).t1(ja3Var, new zcd(b4, ja3Var2, b3));
                return objT2 == jc3Var ? objT2 : woiVar;
        }
    }
}
