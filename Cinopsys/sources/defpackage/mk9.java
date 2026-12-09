package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: loaded from: classes2.dex */
public final class mk9 extends dk4 {
    public final byte E;
    public final byte F;
    public yj9 G;
    public zj9 H;

    public mk9(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.E = (byte) 21;
            this.F = (byte) 22;
        } else {
            this.E = (byte) 22;
            this.F = (byte) 21;
        }
    }

    @Override // defpackage.dk4, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        rj9 rj9Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.G != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                rj9Var = (rj9) headerViewListAdapter.getWrappedAdapter();
            } else {
                rj9Var = (rj9) adapter;
                headersCount = 0;
            }
            zj9 zj9VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= rj9Var.getCount()) ? null : rj9Var.getItem(i);
            zj9 zj9Var = this.H;
            if (zj9Var != zj9VarB) {
                uj9 uj9Var = rj9Var.a;
                if (zj9Var != null) {
                    this.G.d(uj9Var, zj9Var);
                }
                this.H = zj9VarB;
                if (zj9VarB != null) {
                    this.G.l(uj9Var, zj9VarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.E) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (i == this.F) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (rj9) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (rj9) adapter).a.d(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(yj9 yj9Var) {
        this.G = yj9Var;
    }

    @Override // defpackage.dk4, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
