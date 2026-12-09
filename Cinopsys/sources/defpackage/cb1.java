package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class cb1 implements PointerInputEventHandler {
    public final /* synthetic */ jb1 q;
    public final /* synthetic */ nb1 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ float v;
    public final /* synthetic */ d5g w;
    public final /* synthetic */ c4b x;

    public cb1(jb1 jb1Var, nb1 nb1Var, boolean z, float f, d5g d5gVar, c4b c4bVar) {
        this.q = jb1Var;
        this.t = nb1Var;
        this.u = z;
        this.v = f;
        this.w = d5gVar;
        this.x = c4bVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        woi woiVar = woi.a;
        jb1 jb1Var = this.q;
        if (jb1Var != null) {
            Object objV = zr4.v(ombVar, new gb1(new ta(this.w, (byte) 3), this.t, this.v, this.u, new bb1(this.x, (byte) 0), jb1Var, null), ja3Var);
            jc3 jc3Var = jc3.q;
            if (objV != jc3Var) {
                objV = woiVar;
            }
            if (objV == jc3Var) {
                return objV;
            }
        }
        return woiVar;
    }
}
