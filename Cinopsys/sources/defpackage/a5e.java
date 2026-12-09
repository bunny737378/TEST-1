package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class a5e extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ d5e B;
    public int C;
    public wv0 v;
    public HashSet w;
    public HashSet x;
    public pw7 y;
    public pw7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5e(d5e d5eVar, la3 la3Var) {
        super(la3Var);
        this.B = d5eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.m(null, this);
    }
}
