package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class e6i extends ojg implements ut5 {
    public byte A;
    public final /* synthetic */ f7i B;
    public final /* synthetic */ boolean C;
    public int w;
    public m1d x;
    public LinkedHashSet y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6i(f7i f7iVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = f7iVar;
        this.C = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((e6i) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new e6i(this.B, this.C, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int iF;
        m1d m1dVar;
        LinkedHashSet linkedHashSet;
        Object objC;
        LinkedHashSet linkedHashSet2;
        m1d m1dVar2;
        b6i b6iVar;
        r5i r5iVar;
        d6i d6iVar;
        jc3 jc3Var;
        Object objF;
        m1d m1dVar3;
        boolean zBooleanValue;
        boolean z;
        byte b = this.A;
        byte b2 = 2;
        byte b3 = 1;
        ja3 ja3Var = null;
        f7i f7iVar = this.B;
        jc3 jc3Var2 = jc3.q;
        try {
            try {
                try {
                    if (b != 0) {
                        if (b == 1) {
                            iF = this.w;
                            linkedHashSet = this.y;
                            m1dVar = this.x;
                            d26.N(obj);
                            objC = obj;
                        } else {
                            if (b == 2) {
                                iF = this.w;
                                LinkedHashSet linkedHashSet3 = this.y;
                                m1d m1dVar4 = this.x;
                                d26.N(obj);
                                linkedHashSet2 = linkedHashSet3;
                                jc3Var = jc3Var2;
                                m1dVar3 = m1dVar4;
                                objF = obj;
                                zBooleanValue = ((Boolean) objF).booleanValue();
                                if (zBooleanValue && this.C) {
                                    this.x = m1dVar3;
                                    this.y = null;
                                    this.w = iF;
                                    this.z = zBooleanValue;
                                    this.A = (byte) 3;
                                    if (f7iVar.c(linkedHashSet2, this) == jc3Var) {
                                        return jc3Var;
                                    }
                                    z = zBooleanValue;
                                } else {
                                    int i = m1dVar3.q;
                                }
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            }
                            if (b != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z = this.z;
                            m1dVar3 = this.x;
                            d26.N(obj);
                        }
                        int i2 = m1dVar3.q;
                        zBooleanValue = z;
                        return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                    }
                    d26.N(obj);
                    iF = f7iVar.p.f();
                    m1dVar = new m1d();
                    linkedHashSet = new LinkedHashSet();
                    q0b q0bVar = f7iVar.r;
                    this.x = m1dVar;
                    this.y = linkedHashSet;
                    this.w = iF;
                    this.A = (byte) 1;
                    objC = q0bVar.c(this);
                    if (objC == jc3Var2) {
                        return jc3Var2;
                    }
                    objF = f7iVar.f("episode ratings", b6iVar, r5iVar, d6iVar, this);
                    f7iVar = f7iVar;
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    m1dVar3 = m1dVar2;
                    zBooleanValue = ((Boolean) objF).booleanValue();
                    if (zBooleanValue) {
                        int i3 = m1dVar3.q;
                    } else {
                        int i4 = m1dVar3.q;
                    }
                    return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                } catch (Exception e) {
                    e = e;
                    f7iVar = f7iVar;
                    leg.g0(f7iVar.u.a, "Failed to pull episode ratings", e);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                    return new l60(message, e);
                }
                linkedHashSet2 = linkedHashSet;
                m1dVar2 = m1dVar;
                b6iVar = new b6i(b3, iF, ja3Var, f7iVar);
                r5iVar = new r5i(f7iVar, m1dVar2, b2);
                d6iVar = new d6i(f7iVar, m1dVar2, linkedHashSet2, (Set) objC, null, (byte) 0);
                this.x = m1dVar2;
                this.y = linkedHashSet2;
                this.w = iF;
                this.A = (byte) 2;
                jc3Var = jc3Var2;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }
}
