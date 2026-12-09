package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ql7 extends j2 {
    public MotionEvent q;
    public final int t;
    public ArrayList u;

    public ql7(MotionEvent motionEvent, int i) {
        this.q = motionEvent;
        this.t = i;
    }

    @Override // defpackage.k0
    public final int b() {
        return ((ArrayList) d()).size();
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof fe6) {
            return super.contains((fe6) obj);
        }
        return false;
    }

    public final List d() {
        ArrayList arrayList = this.u;
        if (arrayList != null) {
            return arrayList;
        }
        MotionEvent motionEvent = this.q;
        motionEvent.getClass();
        int historySize = motionEvent.getHistorySize();
        ArrayList arrayList2 = new ArrayList(historySize);
        for (int i = 0; i < historySize; i++) {
            int i2 = this.t;
            float historicalX = motionEvent.getHistoricalX(i2, i);
            float historicalY = motionEvent.getHistoricalY(i2, i);
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                arrayList2.add(new fe6(1.0f, motionEvent.getHistoricalEventTime(i), (((long) Float.floatToRawIntBits(historicalX)) << 32) | (((long) Float.floatToRawIntBits(historicalY)) & 4294967295L), 0L));
            }
        }
        this.u = arrayList2;
        this.q = null;
        return arrayList2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (fe6) ((ArrayList) d()).get(i);
    }

    @Override // defpackage.j2, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof fe6) {
            return super.indexOf((fe6) obj);
        }
        return -1;
    }

    @Override // defpackage.j2, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof fe6) {
            return super.lastIndexOf((fe6) obj);
        }
        return -1;
    }
}
