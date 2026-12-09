package j$.time.temporal;

import j$.time.format.b0;
import j$.time.format.c0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public interface TemporalField {
    p B(TemporalAccessor temporalAccessor);

    default TemporalAccessor H(Map map, b0 b0Var, c0 c0Var) {
        return null;
    }

    long O(TemporalAccessor temporalAccessor);

    Temporal U(Temporal temporal, long j);

    boolean isDateBased();

    p range();

    boolean s(TemporalAccessor temporalAccessor);
}
