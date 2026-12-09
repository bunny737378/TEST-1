package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dr extends qg4 {
    public jr d0;
    public qm1 e0;
    public bg5 f0;
    public w04 g0;

    @Override // defpackage.qg4
    public final boolean L1() {
        return this.d0.l.getValue() != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O1(float f, la3 la3Var) {
        zq zqVar;
        l1d l1dVar;
        if (la3Var instanceof zq) {
            zqVar = (zq) la3Var;
            int i = zqVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zqVar.y = i - Integer.MIN_VALUE;
            } else {
                zqVar = new zq(this, la3Var);
            }
        } else {
            zqVar = new zq(this, la3Var);
        }
        Object obj = zqVar.w;
        int i2 = zqVar.y;
        if (i2 == 0) {
            d26.N(obj);
            boolean zD = this.d0.d();
            jc3 jc3Var = jc3.q;
            if (zD) {
                jr jrVar = this.d0;
                zqVar.y = 1;
                if (!jrVar.d()) {
                    m17.a("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
                }
                Object value = jrVar.g.getValue();
                qw3 qw3VarC = jrVar.c();
                float f2 = jrVar.f();
                gt5 gt5Var = jrVar.b;
                if (gt5Var == null) {
                    e77.X("positionalThreshold");
                    throw null;
                }
                pq pqVar = jrVar.c;
                if (pqVar == null) {
                    e77.X("velocityThreshold");
                    throw null;
                }
                Object objR = bn1.r(qw3VarC, f2, f, gt5Var, pqVar);
                Object objF = ((Boolean) jrVar.a.j(objR)).booleanValue() ? bn1.f(jrVar, objR, f, zqVar) : bn1.f(jrVar, value, f, zqVar);
                if (objF != jc3Var) {
                    return objF;
                }
            } else {
                l1d l1dVar2 = new l1d();
                l1dVar2.q = f;
                jr jrVar2 = this.d0;
                br brVar = new br(this, l1dVar2, f, null);
                zqVar.v = l1dVar2;
                zqVar.y = 2;
                if (jr.b(jrVar2, brVar, zqVar) != jc3Var) {
                    l1dVar = l1dVar2;
                }
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(obj);
            return obj;
        }
        if (i2 != 2) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l1dVar = zqVar.v;
        d26.N(obj);
        return new Float(l1dVar.q);
    }

    public final boolean P1() {
        return rn3.S(this).S == eh7.t && this.I == dsa.t;
    }

    public final void Q1(qm1 qm1Var) {
        bg5 nyfVar = qm1Var;
        if (qm1Var == null) {
            tji tjiVar = nq.a;
            mh mhVar = nq.b;
            w04 w04Var = rn3.S(this).R;
            this.g0 = w04Var;
            jr jrVar = this.d0;
            nyfVar = new nyf(new qq(jrVar, mhVar, new pq(w04Var, (byte) 0)), bn1.b, tjiVar);
        }
        this.f0 = nyfVar;
    }

    @Override // defpackage.pz3, defpackage.nmb
    public final void g() {
        W();
        if (this.F) {
            w04 w04Var = rn3.S(this).R;
            w04 w04Var2 = this.g0;
            if (w04Var2 == null || !w04Var2.equals(w04Var)) {
                this.g0 = w04Var;
                Q1(this.e0);
            }
        }
    }

    @Override // defpackage.rr9
    public final void l1() {
        Q1(this.e0);
    }

    @Override // defpackage.qg4
    public final Object x1(kd kdVar, ii iiVar) {
        Object objB = jr.b(this.d0, new yq(kdVar, this, (ja3) null), iiVar);
        return objB == jc3.q ? objB : woi.a;
    }
}
