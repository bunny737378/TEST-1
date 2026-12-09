package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class j58 implements View.OnTouchListener {
    public final /* synthetic */ k58 q;

    public j58(k58 k58Var) {
        this.q = k58Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        k58 k58Var = this.q;
        g58 g58Var = k58Var.I;
        Handler handler = k58Var.M;
        e80 e80Var = k58Var.Q;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && e80Var != null && e80Var.isShowing() && x >= 0 && x < e80Var.getWidth() && y >= 0 && y < e80Var.getHeight()) {
            handler.postDelayed(g58Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(g58Var);
        return false;
    }
}
