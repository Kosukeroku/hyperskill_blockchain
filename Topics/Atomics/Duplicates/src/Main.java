import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

class MyList {
    public void removeDuplicates(AtomicReference<List<Integer>> list) {

        List<Integer> values = list.get().stream().distinct().collect(Collectors.toList());
        list.set(values);

    }
}