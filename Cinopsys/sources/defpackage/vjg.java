package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vjg extends rr9 implements omb, w04, nmb {
    public Object G;
    public Object H;
    public Object[] I;
    public PointerInputEventHandler J;
    public p4g K;
    public bmb L = rjg.a;
    public final h4a M;
    public final h4a N;
    public final h4a O;
    public bmb P;
    public long Q;

    public vjg(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.G = obj;
        this.H = obj2;
        this.I = objArr;
        this.J = pointerInputEventHandler;
        h4a h4aVar = new h4a(0, new ujg[16]);
        this.M = h4aVar;
        this.N = h4aVar;
        this.O = new h4a(0, new ujg[16]);
        this.Q = 0L;
    }

    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        this.Q = j;
        if (cmbVar == cmb.q) {
            this.L = bmbVar;
        }
        ja3 ja3Var = null;
        if (this.K == null) {
            this.K = i53.A(h1(), null, lc3.v, new k62(this, ja3Var, (byte) 15), 1);
        }
        u1(bmbVar, cmbVar);
        List list = bmbVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!q7b.E((jmb) list.get(i))) {
                this.P = bmbVar;
            }
        }
        bmbVar = null;
        this.P = bmbVar;
    }

    @Override // defpackage.nmb
    public final void V0() {
        v1();
    }

    @Override // defpackage.nmb
    public final void W() {
        bmb bmbVar = this.P;
        if (bmbVar != null) {
            List list = bmbVar.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((jmb) list.get(i)).h()) {
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        jmb jmbVar = (jmb) list.get(i2);
                        arrayList.add(new jmb(jmbVar.d(), jmbVar.p(), jmbVar.g(), jmbVar.i(), jmbVar.p(), jmbVar.g(), jmbVar.h(), jmbVar.h(), jmbVar.o()));
                    }
                    bmb bmbVar2 = new bmb(arrayList, null);
                    this.L = bmbVar2;
                    u1(bmbVar2, cmb.q);
                    u1(bmbVar2, cmb.t);
                    u1(bmbVar2, cmb.u);
                    this.P = null;
                    return;
                }
            }
        }
    }

    @Override // defpackage.w04
    public final float b() {
        return rn3.S(this).R.b();
    }

    @Override // defpackage.pz3, defpackage.nmb
    public final void g() {
        v1();
    }

    @Override // defpackage.rr9
    public final void m1() {
        v1();
    }

    @Override // defpackage.w04
    public final float r0() {
        return rn3.S(this).R.r0();
    }

    public final Object t1(ja3 ja3Var, ut5 ut5Var) {
        fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
        fy1Var.w();
        ujg ujgVar = new ujg(this, fy1Var);
        synchronized (this.N) {
            this.M.b(ujgVar);
            new ojd(ayc.J(ayc.t(ujgVar, ujgVar, ut5Var)), jc3.q).f(woi.a);
        }
        fy1Var.y(new uw(ujgVar, (byte) 13));
        return fy1Var.t();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:6:0x000d, B:12:0x001a, B:13:0x001f, B:14:0x0020, B:17:0x002c, B:19:0x0034, B:21:0x0038, B:22:0x003d, B:23:0x0040, B:25:0x0049, B:27:0x0051, B:29:0x0055), top: B:39:0x000d }] */
    public final void u1(bmb bmbVar, cmb cmbVar) {
        Object[] objArr;
        int i;
        int i2;
        ujg ujgVar;
        fy1 fy1Var;
        fy1 fy1Var2;
        synchronized (this.N) {
            h4a h4aVar = this.O;
            h4aVar.d(h4aVar.u, this.M);
        }
        try {
            int iOrdinal = cmbVar.ordinal();
            if (iOrdinal == 0) {
                h4a h4aVar2 = this.O;
                objArr = h4aVar2.q;
                i = h4aVar2.u;
                for (i2 = 0; i2 < i; i2++) {
                    ujgVar = (ujg) objArr[i2];
                    if (cmbVar != ujgVar.v && (fy1Var = ujgVar.u) != null) {
                        ujgVar.u = null;
                        fy1Var.f(bmbVar);
                    }
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new wv2();
                }
                h4a h4aVar3 = this.O;
                objArr = h4aVar3.q;
                i = h4aVar3.u;
                while (i2 < i) {
                    ujgVar = (ujg) objArr[i2];
                    if (cmbVar != ujgVar.v) {
                    }
                }
            } else {
                h4a h4aVar4 = this.O;
                int i3 = h4aVar4.u - 1;
                Object[] objArr2 = h4aVar4.q;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        ujg ujgVar2 = (ujg) objArr2[i3];
                        if (cmbVar == ujgVar2.v && (fy1Var2 = ujgVar2.u) != null) {
                            ujgVar2.u = null;
                            fy1Var2.f(bmbVar);
                        }
                        i3--;
                    }
                }
            }
            this.O.i();
        } catch (Throwable th) {
            this.O.i();
            throw th;
        }
    }

    public final void v1() {
        p4g p4gVar = this.K;
        if (p4gVar != null) {
            p4gVar.H(new vr9((byte) 1));
            this.K = null;
        }
    }
}
