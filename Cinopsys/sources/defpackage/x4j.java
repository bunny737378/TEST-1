package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class x4j extends la3 {
    public int A;
    public String v;
    public ArrayList w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ w6j z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.z = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.q(null, null, false, this);
    }
}
