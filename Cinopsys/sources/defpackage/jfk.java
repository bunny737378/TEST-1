package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class jfk extends la3 {
    public int A;
    public int v;
    public LinkedHashMap w;
    public LinkedHashMap x;
    public /* synthetic */ Object y;
    public final /* synthetic */ mfk z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfk(mfk mfkVar, la3 la3Var) {
        super(la3Var);
        this.z = mfkVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.h(0, this);
    }
}
