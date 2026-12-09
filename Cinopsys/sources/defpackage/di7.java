package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class di7 {
    public final an a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public an h;
    public final /* synthetic */ byte j;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public di7(an anVar, byte b) {
        this.j = b;
        this.a = anVar;
    }

    public final void a(vm vmVar, int i, gca gcaVar) {
        float f = i;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        while (true) {
            switch (this.j) {
                case 0:
                    s0b s0bVar = gcaVar.n0;
                    if (s0bVar != null) {
                        m56 m56Var = (m56) s0bVar;
                        float[] fArrB = m56Var.b();
                        if (!m56Var.K) {
                            jFloatToRawIntBits = vl8.b(jFloatToRawIntBits, fArrB);
                        }
                    }
                    jFloatToRawIntBits = bv3.G(jFloatToRawIntBits, gcaVar.Z);
                    break;
                default:
                    qg8 qg8VarO1 = gcaVar.o1();
                    qg8VarO1.getClass();
                    long j = qg8VarO1.N;
                    jFloatToRawIntBits = rma.i((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L), jFloatToRawIntBits);
                    break;
            }
            gcaVar = gcaVar.Q;
            gcaVar.getClass();
            if (gcaVar.equals(this.a.k())) {
                int iRound = Math.round(vmVar instanceof yk6 ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
                HashMap map = this.i;
                if (map.containsKey(vmVar)) {
                    int iIntValue = ((Number) jk8.R(vmVar, map)).intValue();
                    yk6 yk6Var = ym.a;
                    iRound = ((Number) vmVar.a.p(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                }
                map.put(vmVar, Integer.valueOf(iRound));
                return;
            }
            if (b(gcaVar).containsKey(vmVar)) {
                float fC = c(gcaVar, vmVar);
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L);
            }
        }
    }

    public final Map b(gca gcaVar) {
        switch (this.j) {
            case 0:
                return gcaVar.L0().c();
            default:
                qg8 qg8VarO1 = gcaVar.o1();
                qg8VarO1.getClass();
                return qg8VarO1.L0().c();
        }
    }

    public final int c(gca gcaVar, vm vmVar) {
        switch (this.j) {
            case 0:
                return gcaVar.f0(vmVar);
            default:
                qg8 qg8VarO1 = gcaVar.o1();
                qg8VarO1.getClass();
                return qg8VarO1.f0(vmVar);
        }
    }

    public final boolean d() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean e() {
        h();
        return this.h != null;
    }

    public final void f() {
        this.b = true;
        an anVar = this.a;
        an anVarP = anVar.p();
        if (anVarP == null) {
            return;
        }
        if (this.c) {
            anVarP.d0();
        } else if (this.e || this.d) {
            anVarP.requestLayout();
        }
        if (this.f) {
            anVar.d0();
        }
        if (this.g) {
            anVar.requestLayout();
        }
        anVarP.c().f();
    }

    public final void g() {
        HashMap map = this.i;
        map.clear();
        j0 j0Var = new j0((Object) this, (byte) 4);
        an anVar = this.a;
        anVar.M(j0Var);
        map.putAll(b(anVar.k()));
        this.b = false;
    }

    public final void h() {
        di7 di7VarC;
        di7 di7VarC2;
        boolean zD = d();
        an anVar = this.a;
        if (!zD) {
            an anVarP = anVar.p();
            if (anVarP == null) {
                return;
            }
            anVar = anVarP.c().h;
            if (anVar == null || !anVar.c().d()) {
                an anVar2 = this.h;
                if (anVar2 == null || anVar2.c().d()) {
                    return;
                }
                an anVarP2 = anVar2.p();
                if (anVarP2 != null && (di7VarC2 = anVarP2.c()) != null) {
                    di7VarC2.h();
                }
                an anVarP3 = anVar2.p();
                anVar = (anVarP3 == null || (di7VarC = anVarP3.c()) == null) ? null : di7VarC.h;
            }
        }
        this.h = anVar;
    }
}
