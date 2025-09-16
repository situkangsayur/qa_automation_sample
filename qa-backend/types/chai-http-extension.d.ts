import 'chai';

declare module 'chai' {
  namespace ChaiHttp {
    interface Response {
      status: number;
      body: any;
      headers: Record<string, string>;
    }
    interface Agent {
      keepOpen(): Agent;
      get(path: string): any;
      post(path: string): any;
      put(path: string): any;
      delete(path: string): any;
      close(): void;
    }
  }

  interface ChaiStatic {
    request(server: string | Function): ChaiHttp.Agent;
  }
}