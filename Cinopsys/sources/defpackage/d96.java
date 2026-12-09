package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class d96 extends rr9 implements nmb {
    public final y86 G;
    public final y86 H;
    public boolean I;

    public d96(y86 y86Var, y86 y86Var2) {
        this.G = y86Var;
        this.H = y86Var2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0237  */
    /* JADX WARN: Code duplicated, block: B:58:0x010e  */
    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        jmb jmbVar;
        rma rmaVarA;
        char c;
        long j2;
        Object next;
        Object next2;
        Object next3;
        Object objPrevious;
        rma rmaVarK;
        boolean z;
        jmb jmbVar2;
        Object next4;
        bmbVar.getClass();
        if (cmbVar == cmb.u) {
            this.I = false;
            h16 h16Var = (h16) this.G.b();
            if (h16Var != null) {
                w86 w86Var = (w86) this.H.b();
                w86Var.getClass();
                qy5 qy5Var = h16Var.w;
                if (qy5Var != null) {
                    long j3 = w86Var.a.t0;
                    float fG = ((fzi) w86Var.a(x13.p)).g();
                    List list = bmbVar.a;
                    if (qy5Var.C) {
                        return;
                    }
                    boolean Z = s06.Z(j3);
                    imb imbVar = qy5Var.q;
                    if (imbVar != null) {
                        long j4 = imbVar.a;
                        Iterator it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next4 = null;
                                break;
                            }
                            next4 = it.next();
                        } while (!imb.a(((jmb) next4).d(), j4));
                        jmbVar = (jmb) next4;
                    } else {
                        jmbVar = null;
                    }
                    if (jmbVar != null && jmbVar.q() && q7b.f0(jmbVar)) {
                        rmaVarA = Z ? qy5Var.a(jmbVar.g(), j3) : null;
                        qy5Var.r = qy5Var.q;
                        qy5Var.q = null;
                        qy5Var.t = false;
                    } else {
                        rmaVarA = null;
                    }
                    if (Z) {
                        byte b = bmbVar.f;
                        j2 = 4294967295L;
                        if (b == 4 || b == 3) {
                            ListIterator listIterator = list.listIterator(list.size());
                            do {
                                if (!listIterator.hasPrevious()) {
                                    c = ' ';
                                    objPrevious = null;
                                    break;
                                } else {
                                    objPrevious = listIterator.previous();
                                    jmbVar2 = (jmb) objPrevious;
                                    c = ' ';
                                    if (smb.b(jmbVar2.o(), 2)) {
                                        break;
                                    }
                                }
                            } while (!smb.b(jmbVar2.o(), 3));
                            jmb jmbVar3 = (jmb) objPrevious;
                            if (jmbVar3 != null && (rmaVarK = e9e.K(jmbVar3.g())) != null) {
                                long j5 = rmaVarK.a;
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> c));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 >> c));
                                if (0.0f > fIntBitsToFloat2 || fIntBitsToFloat2 > fIntBitsToFloat) {
                                    z = false;
                                } else {
                                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j3 & 4294967295L));
                                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j5 & 4294967295L));
                                    if (0.0f > fIntBitsToFloat4 || fIntBitsToFloat4 > fIntBitsToFloat3) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                                qy5Var.s = z;
                                if (z) {
                                    qy5Var.v = rmaVarK;
                                }
                            }
                        } else {
                            c = ' ';
                        }
                    } else {
                        c = ' ';
                        j2 = 4294967295L;
                    }
                    if (bmbVar.f == 5) {
                        qy5Var.s = false;
                    }
                    if (qy5Var.q == null) {
                        imb imbVar2 = qy5Var.r;
                        if (imbVar2 != null) {
                            long j6 = imbVar2.a;
                            Iterator it2 = list.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it2.next();
                            } while (!imb.a(((jmb) next3).d(), j6));
                            jmb jmbVar4 = (jmb) next3;
                            if (jmbVar4 != null) {
                                if (Z && !qy5Var.y.isEmpty()) {
                                    rmaVarA = qy5Var.a(jmbVar4.g(), j3);
                                }
                                if (q7b.E(jmbVar4)) {
                                    qy5Var.r = null;
                                }
                            }
                        }
                        Iterator it3 = list.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                        } while (!q7b.C((jmb) next2));
                        jmb jmbVar5 = (jmb) next2;
                        if (jmbVar5 != null) {
                            qy5Var.r = null;
                            qy5Var.q = new imb(jmbVar5.d());
                            qy5Var.t = true;
                            if (Z) {
                                rmaVarA = qy5Var.a(jmbVar5.g(), j3);
                            }
                        }
                    } else {
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it4.next();
                            long jD = ((jmb) next).d();
                            imb imbVar3 = qy5Var.q;
                            if (imbVar3 != null && jD == imbVar3.a) {
                                break;
                            }
                        }
                        jmb jmbVar6 = (jmb) next;
                        if (jmbVar6 != null) {
                            if (Z) {
                                rmaVarA = qy5Var.a(jmbVar6.g(), j3);
                            }
                            if (q7b.E(jmbVar6)) {
                                qy5Var.q = null;
                                qy5Var.t = false;
                            } else if (Z) {
                                long jG = jmbVar6.g();
                                if (((((jG & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
                                    int i = (int) (jG >> c);
                                    float f = -fG;
                                    if (Float.intBitsToFloat(i) < f || Float.intBitsToFloat(i) > Float.intBitsToFloat((int) (j3 >> c)) + fG) {
                                        qy5Var.r = qy5Var.q;
                                        qy5Var.q = null;
                                        qy5Var.t = false;
                                    } else {
                                        int i2 = (int) (jG & j2);
                                        if (Float.intBitsToFloat(i2) < f || Float.intBitsToFloat(i2) > Float.intBitsToFloat((int) (j3 & j2)) + fG) {
                                            qy5Var.r = qy5Var.q;
                                            qy5Var.q = null;
                                            qy5Var.t = false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    qy5Var.l(j3, rmaVarA);
                }
            }
        }
    }

    @Override // defpackage.nmb
    public final void W() {
        t1((h16) this.G.b());
    }

    public final void t1(h16 h16Var) {
        if (this.I) {
            return;
        }
        this.I = true;
        if (h16Var != null) {
            w86 w86Var = (w86) this.H.b();
            w86Var.getClass();
            qy5 qy5Var = h16Var.w;
            if (qy5Var != null) {
                long j = w86Var.a.t0;
                if (qy5Var.C) {
                    return;
                }
                qy5Var.s = false;
                qy5Var.q = null;
                qy5Var.t = false;
                qy5Var.r = null;
                qy5Var.l(j, null);
            }
        }
    }
}
