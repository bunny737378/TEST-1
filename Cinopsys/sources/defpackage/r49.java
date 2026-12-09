package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class r49 extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ s49 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r49(s49 s49Var, la3 la3Var) {
        super(la3Var);
        this.x = s49Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Serializable serializableB = this.x.b(this);
        return serializableB == jc3.q ? serializableB : new dcd(serializableB);
    }
}
