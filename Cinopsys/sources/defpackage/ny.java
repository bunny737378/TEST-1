package defpackage;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class ny extends ojg implements ut5 {
    public final /* synthetic */ w4h A;
    public final /* synthetic */ j27 B;
    public final /* synthetic */ lw C;
    public final /* synthetic */ ww6 D;
    public final /* synthetic */ tpd E;
    public final /* synthetic */ b1h F;
    public final /* synthetic */ fzi G;
    public final /* synthetic */ c1h H;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ c4a y;
    public final /* synthetic */ egi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny(c4a c4aVar, egi egiVar, w4h w4hVar, j27 j27Var, lw lwVar, ww6 ww6Var, tpd tpdVar, b1h b1hVar, fzi fziVar, c1h c1hVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = c4aVar;
        this.z = egiVar;
        this.A = w4hVar;
        this.B = j27Var;
        this.C = lwVar;
        this.D = ww6Var;
        this.E = tpdVar;
        this.F = b1hVar;
        this.G = fziVar;
        this.H = c1hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        ((ny) v((ja3) obj2, (hc3) obj)).x(woi.a);
        return jc3.q;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ny nyVar = new ny(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
        nyVar.x = obj;
        return nyVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        hc3 hc3Var = (hc3) this.x;
        boolean z = this.w;
        ja3 ja3Var = null;
        if (z) {
            if (z) {
                throw lra.f(obj);
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        final j1d j1dVar = new j1d();
        final m1d m1dVar = new m1d();
        egi egiVar = this.z;
        final j27 j27Var = this.B;
        i53.A(hc3Var, null, lc3.v, new kd((Object) egiVar, (Object) j27Var, (Object) j1dVar, (Object) m1dVar, (ja3) null, (byte) 2), 1);
        c4a c4aVar = this.y;
        if (c4aVar != null) {
            i53.A(hc3Var, null, null, new cr((byte) 2, ja3Var, c4aVar, j27Var), 3);
        }
        final yh3 yh3Var = new yh3(this.z, this.A, j27Var, hc3Var);
        final egi egiVar2 = this.z;
        final ww6 ww6Var = this.D;
        final tpd tpdVar = this.E;
        final w4h w4hVar = this.A;
        final b1h b1hVar = this.F;
        final fzi fziVar = this.G;
        final c1h c1hVar = this.H;
        ekb ekbVar = new ekb() { // from class: ky
            @Override // defpackage.ekb
            public final InputConnection a(EditorInfo editorInfo) {
                j1d j1dVar2 = j1dVar;
                j1dVar2.q = false;
                m1d m1dVar2 = m1dVar;
                m1dVar2.q = 0;
                egi egiVar3 = egiVar2;
                my myVar = new my(new dx3(egiVar3), egiVar3, j27Var, tpdVar, yh3Var, j1dVar2, m1dVar2, w4hVar, b1hVar, fziVar, c1hVar);
                ry1.L(editorInfo, egiVar3.f(), egiVar3.f().v, ww6Var);
                return new j6g(myVar, editorInfo);
            }
        };
        this.x = null;
        this.w = true;
        this.C.a(ekbVar, this);
        return jc3.q;
    }
}
