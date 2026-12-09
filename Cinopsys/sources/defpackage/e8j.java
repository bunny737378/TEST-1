package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e8j extends la3 {
    public int A;
    public Iterator v;
    public wv0 w;
    public yc1 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f8j z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8j(f8j f8jVar, la3 la3Var) {
        super(la3Var);
        this.z = f8jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(this);
    }
}
