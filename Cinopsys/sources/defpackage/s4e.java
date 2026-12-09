package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class s4e extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ d5e B;
    public int C;
    public x1j v;
    public HashSet w;
    public HashSet x;
    public String y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4e(d5e d5eVar, la3 la3Var) {
        super(la3Var);
        this.B = d5eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.f(null, null, null, false, this);
    }
}
