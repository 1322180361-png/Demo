package org.example;
import com.lmax.disruptor.*;
import com.lmax.disruptor.dsl.Disruptor;
import com.lmax.disruptor.util.DaemonThreadFactory;
import org.springframework.security.crypto.password.PasswordEncoder;

// 1. 定义事件
class LongEvent {
    private long value;
    public void set(long v) { value = v; }
    public long get() { return value; }
}
// 2. 事件工厂
class LongEventFactory implements EventFactory<LongEvent> {
    @Override
    public LongEvent newInstance() {
        return new LongEvent();
    }
}

// 3. 消费者处理器
class LongEventHandler implements EventHandler<LongEvent> {
    @Override
    public void onEvent(LongEvent event, long sequence, boolean endOfBatch) {
        System.out.println("消费：" + event.get());
    }
}


public class Main {
    public static void main(String[] args) {
// 环形缓冲区大小，必须是2的幂
        int ringBufferSize = 1024;
        Disruptor<LongEvent> disruptor = new Disruptor<>(
                new LongEventFactory(),
                ringBufferSize,
                DaemonThreadFactory.INSTANCE
        );
        // 设置消费者
        disruptor.handleEventsWith(new LongEventHandler());
        disruptor.start();

        // 获取RingBuffer生产消息
        RingBuffer<LongEvent> ringBuffer = disruptor.getRingBuffer();
        long seq = ringBuffer.next();
        try {
            LongEvent event = ringBuffer.get(seq);
            event.set(1001);
        } finally {
            ringBuffer.publish(seq);
        }

        disruptor.shutdown();
    }

}