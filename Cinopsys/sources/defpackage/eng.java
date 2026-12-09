package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eng extends fu5 implements et5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ e4a B;
    public final /* synthetic */ e4a C;
    public final /* synthetic */ ti8 D;
    public final /* synthetic */ Context E;
    public final /* synthetic */ j87 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eng(j87 j87Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, ti8 ti8Var, Context context) {
        super(0, d77.class, "onDriveToggle", "SyncPickerPage$onDriveToggle(Lcom/cinopsys/movieshows/ui/screens/intro/IntroViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroid/content/Context;)V", 0);
        this.z = j87Var;
        this.A = e4aVar;
        this.B = e4aVar2;
        this.C = e4aVar3;
        this.D = ti8Var;
        this.E = context;
    }

    @Override // defpackage.et5
    public final Object b() {
        e4a e4aVar = this.A;
        if (((Boolean) e4aVar.getValue()).booleanValue()) {
            e4aVar.setValue(Boolean.FALSE);
        } else if (((Boolean) this.B.getValue()).booleanValue()) {
            e4aVar.setValue(Boolean.TRUE);
        } else {
            hyd hydVar = new hyd(this.C, this.D, (byte) 23);
            fng fngVar = new fng((byte) 1, e4aVar, this.E);
            j87 j87Var = this.z;
            i53.A(e9e.r(j87Var), null, null, new xg3(j87Var, hydVar, fngVar, null, (byte) 28), 3);
        }
        return woi.a;
    }
}
