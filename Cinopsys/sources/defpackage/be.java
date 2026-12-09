package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: classes2.dex */
public final class be extends aq5 {
    public final /* synthetic */ byte B = 0;
    public final /* synthetic */ View C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.C = actionMenuItemView;
    }

    @Override // defpackage.aq5
    public final q1f b() {
        de deVar;
        byte b = this.B;
        View view = this.C;
        switch (b) {
            case 0:
                ce ceVar = ((ActionMenuItemView) view).F;
                if (ceVar == null || (deVar = ((ee) ceVar).a.L) == null) {
                    return null;
                }
                return deVar.a();
            default:
                de deVar2 = ((fe) view).v.K;
                if (deVar2 != null) {
                    return deVar2.a();
                }
                return null;
        }
    }

    @Override // defpackage.aq5
    public final boolean c() {
        q1f q1fVarB;
        byte b = this.B;
        View view = this.C;
        switch (b) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                tj9 tj9Var = actionMenuItemView.D;
                return tj9Var != null && tj9Var.a(actionMenuItemView.A) && (q1fVarB = b()) != null && q1fVarB.b();
            default:
                ((fe) view).v.l();
                return true;
        }
    }

    @Override // defpackage.aq5
    public final boolean d() {
        switch (this.B) {
            case 1:
                ge geVar = ((fe) this.C).v;
                if (geVar.M != null) {
                    return false;
                }
                geVar.g();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(fe feVar, fe feVar2) {
        super(feVar2);
        this.C = feVar;
    }
}
