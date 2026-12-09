package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lo1 extends fu5 implements et5 {
    public final /* synthetic */ gca A;
    public final /* synthetic */ e5 B;
    public final /* synthetic */ mo1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo1(mo1 mo1Var, gca gcaVar, e5 e5Var) {
        super(0, d77.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.z = mo1Var;
        this.A = gcaVar;
        this.B = e5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        return mo1.t1(this.z, this.A, this.B);
    }
}
