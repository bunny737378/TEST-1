package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uu2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ cv2 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu2(cv2 cv2Var, la3 la3Var) {
        super(la3Var);
        this.w = cv2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.m(this);
    }
}
