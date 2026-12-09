package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rh extends la3 {
    public int A;
    public String v;
    public ArrayList w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ th z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh(th thVar, la3 la3Var) {
        super(la3Var);
        this.z = thVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.e(null, this);
    }
}
