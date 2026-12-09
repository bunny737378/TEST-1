package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ydf extends la3 {
    public int A;
    public String v;
    public ArrayList w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qef z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydf(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.z = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.k(null, this);
    }
}
