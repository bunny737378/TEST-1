package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class i9f extends la3 {
    public e4f A;
    public String B;
    public k9f C;
    public int D;
    public /* synthetic */ Object E;
    public final /* synthetic */ k9f F;
    public int G;
    public String v;
    public Set w;
    public je0 x;
    public ArrayList y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9f(k9f k9fVar, la3 la3Var) {
        super(la3Var);
        this.F = k9fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.a(0, this, null);
    }
}
